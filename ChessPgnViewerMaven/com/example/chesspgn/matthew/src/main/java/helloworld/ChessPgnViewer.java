package helloworld;

package com.example.chesspgn;

import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.Piece;
import com.github.bhlangonijr.chesslib.Square;
import com.github.bhlangonijr.chesslib.game.Game;
import com.github.bhlangonijr.chesslib.game.GameResult;
import com.github.bhlangonijr.chesslib.move.Move;
import com.github.bhlangonijr.chesslib.move.MoveList;
import com.github.bhlangonijr.chesslib.pgn.PgnHolder;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.prefs.Preferences;

public class ChessPgnViewer extends JFrame {
    private static final String LAST_PGN_KEY = "lastPgnPath";
    private static final String LAST_GAME_KEY = "lastGameIndex";
    private static final String LAST_PLY_KEY = "lastPly";
    private static final String LAST_FILTER_PLAYER_KEY = "lastFilterPlayer";
    private static final String LAST_FILTER_WINS_KEY = "lastFilterWins";
    private static final String LAST_GAMES_SCROLL_KEY = "lastGamesScroll";

    private final DefaultListModel<String> gameModel = new DefaultListModel<>();
    private final JList<String> gameList = new JList<>(gameModel);
    private final JScrollPane gamesScroll = new JScrollPane(gameList);
    private final DefaultListModel<String> moveModel = new DefaultListModel<>();
    private final JList<String> moveList = new JList<>(moveModel);
    private final BoardPanel boardPanel = new BoardPanel();
    private final JLabel status = new JLabel("Open a PGN file to begin.");
    private final JLabel gameInfo = new JLabel("No game selected");    
    private final JButton previous = new JButton("◀ Previous");
    private final JButton next = new JButton("Next ▶");
    private final JButton filter = new JButton("Filter...");
    private final JButton clearFilter = new JButton("Clear Filter");

    private List<Game> games = List.of();
    private final List<Game> visibleGames = new ArrayList<>();
    private String filterPlayer;
    private boolean filterPlayerWins = true;
    private List<String> positions = List.of();
    private List<String> sanMoves = List.of();
    private int currentPly = 0;
    private File currentFile;

    public ChessPgnViewer() {
        super("Java Chess PGN Viewer");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveOpenFileOnClose();
                dispose();
                System.exit(0);
            }
        });
        setMinimumSize(new Dimension(900, 650));
        setSize(1100, 760);
        setLocationRelativeTo(null);

        JButton open = new JButton("Open PGN...");
        open.addActionListener(e -> openPgn());
        previous.addActionListener(e -> goTo(currentPly - 1));
        next.addActionListener(e -> goTo(currentPly + 1));
        JButton flip = new JButton("Flip Board");
        flip.addActionListener(e -> boardPanel.flip());
        filter.addActionListener(e -> openFilterDialog());
        clearFilter.addActionListener(e -> clearFilter());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(open);
        top.add(filter);
        top.add(clearFilter);
        top.add(previous);
        top.add(next);
        top.add(flip);
        top.add(new JLabel("  Keyboard: ↑ Previous  ↓ Next  Home Start  End Finish"));
        add(top, BorderLayout.NORTH);

        gameList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        gameList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && gameList.getSelectedIndex() >= 0) {
                loadGame(visibleGames.get(gameList.getSelectedIndex()));
            }
        });
        gamesScroll.setBorder(BorderFactory.createTitledBorder("Games"));

        moveList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        moveList.setLayoutOrientation(JList.HORIZONTAL_WRAP);
        moveList.setVisibleRowCount(-1);
        moveList.setFixedCellWidth(90);
        moveList.setFixedCellHeight(22);
        moveList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && moveList.getSelectedIndex() >= 0) {
                goTo(moveList.getSelectedIndex() + 1);
            }
        });
        JScrollPane movesScroll = new JScrollPane(moveList);
        movesScroll.setBorder(BorderFactory.createTitledBorder("Moves"));

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBorder(new EmptyBorder(10, 10, 10, 10));
        center.add(boardPanel, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout(6, 6));
        right.setPreferredSize(new Dimension(300, 500));
        right.add(gameInfo, BorderLayout.NORTH);
        right.add(movesScroll, BorderLayout.CENTER);
        center.add(right, BorderLayout.EAST);

        add(gamesScroll, BorderLayout.WEST);
        gamesScroll.setPreferredSize(new Dimension(260, 500));
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(new EmptyBorder(6, 12, 8, 12));
        bottom.add(status, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        installKeys();
        updateControls();
        restoreLastPgn();
    }

        private void installKeys() {

    KeyboardFocusManager.getCurrentKeyboardFocusManager()
        .addKeyEventDispatcher(new KeyEventDispatcher() {

            @Override
            public boolean dispatchKeyEvent(KeyEvent e) {

                if (e.getID() != KeyEvent.KEY_PRESSED) {
                    return false;
                }

                switch (e.getKeyCode()) {

                    case KeyEvent.VK_UP:
                    case KeyEvent.VK_LEFT:
                        goTo(currentPly - 1);
                        return true;

                    case KeyEvent.VK_DOWN:
                    case KeyEvent.VK_RIGHT:
                        goTo(currentPly + 1);
                        return true;

                    case KeyEvent.VK_HOME:
                        goTo(0);
                        return true;

                    case KeyEvent.VK_END:
                        goTo(positions.size() - 1);
                        return true;

                    case KeyEvent.VK_PAGE_UP:
                        goTo(Math.max(0, currentPly - 10));
                        return true;

                    case KeyEvent.VK_PAGE_DOWN:
                        goTo(Math.min(positions.size() - 1,
                                      currentPly + 10));
                        return true;
                }

                return false;
            }
        });
}

    private void openPgn() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Open PGN file");
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PGN files (*.pgn)", "pgn"));
        String lastPath = savedLastPgnPath();
        if (!lastPath.isBlank()) {
            File parent = new File(lastPath).getParentFile();
            if (parent != null && parent.isDirectory()) chooser.setCurrentDirectory(parent);
        }
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        File selected = chooser.getSelectedFile();
        try {
            filterPlayer = null;
            loadPgnFile(selected);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not read PGN file:\n" + ex.getMessage(),
                    "PGN Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void restoreLastPgn() {
        String path = savedLastPgnPath();
        if (path.isBlank()) return;
        File file = new File(path);
        if (!file.isFile()) return;
        int gameIndex = savedLastGameIndex();
        int ply = savedLastPly();
        String savedPlayer = savedFilterPlayer();
        boolean savedWins = savedFilterWins();
        int scroll = savedGamesScroll();
        try {
            if (!savedPlayer.isBlank()) {
                filterPlayer = savedPlayer;
                filterPlayerWins = savedWins;
            }
            loadPgnFile(file);
            if (gameIndex >= 0 && gameIndex < games.size()) {
                int visibleIndex = visibleGames.indexOf(games.get(gameIndex));
                if (visibleIndex >= 0) {
                    gameList.setSelectedIndex(visibleIndex);
                    goTo(ply);
                }
            }
            final int savedScroll = scroll;
            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = gamesScroll.getVerticalScrollBar();
                bar.setValue(Math.max(bar.getMinimum(), Math.min(savedScroll, bar.getMaximum())));
            });
        } catch (Exception ignored) {
        }
    }

    private String savedLastPgnPath() {
        try {
            return Preferences.userNodeForPackage(ChessPgnViewer.class).get(LAST_PGN_KEY, "");
        } catch (Exception ignored) {
            return "";
        }
    }

    private int savedLastGameIndex() {
        try {
            return Preferences.userNodeForPackage(ChessPgnViewer.class).getInt(LAST_GAME_KEY, -1);
        } catch (Exception ignored) {
            return -1;
        }
    }

    private int savedLastPly() {
        try {
            return Preferences.userNodeForPackage(ChessPgnViewer.class).getInt(LAST_PLY_KEY, 0);
        } catch (Exception ignored) {
            return 0;
        }
    }

    private String savedFilterPlayer() {
        try {
            return Preferences.userNodeForPackage(ChessPgnViewer.class).get(LAST_FILTER_PLAYER_KEY, "");
        } catch (Exception ignored) {
            return "";
        }
    }

    private boolean savedFilterWins() {
        try {
            return Preferences.userNodeForPackage(ChessPgnViewer.class).getBoolean(LAST_FILTER_WINS_KEY, true);
        } catch (Exception ignored) {
            return true;
        }
    }

    private int savedGamesScroll() {
        try {
            return Preferences.userNodeForPackage(ChessPgnViewer.class).getInt(LAST_GAMES_SCROLL_KEY, 0);
        } catch (Exception ignored) {
            return 0;
        }
    }

    private void saveOpenFileOnClose() {
        if (currentFile != null && currentFile.isFile()) {
            int selected = gameList.getSelectedIndex();
            int gameIndex = (selected >= 0 && selected < visibleGames.size())
                    ? games.indexOf(visibleGames.get(selected)) : -1;
            saveLastPgnPath(currentFile.getAbsolutePath(), gameIndex, currentPly,
                    filterPlayer, filterPlayerWins, gamesScroll.getVerticalScrollBar().getValue());
        } else {
            clearLastPgnPath();
        }
    }

    private void saveLastPgnPath(String path, int gameIndex, int ply,
                                 String filterPlayer, boolean filterWins, int gamesScrollValue) {
        try {
            Preferences prefs = Preferences.userNodeForPackage(ChessPgnViewer.class);
            prefs.put(LAST_PGN_KEY, path);
            prefs.putInt(LAST_GAME_KEY, gameIndex);
            prefs.putInt(LAST_PLY_KEY, ply);
            prefs.put(LAST_FILTER_PLAYER_KEY, filterPlayer == null ? "" : filterPlayer);
            prefs.putBoolean(LAST_FILTER_WINS_KEY, filterWins);
            prefs.putInt(LAST_GAMES_SCROLL_KEY, gamesScrollValue);
            prefs.flush();
        } catch (Exception ignored) {
        }
    }

    private void clearLastPgnPath() {
        try {
            Preferences prefs = Preferences.userNodeForPackage(ChessPgnViewer.class);
            prefs.remove(LAST_PGN_KEY);
            prefs.remove(LAST_GAME_KEY);
            prefs.remove(LAST_PLY_KEY);
            prefs.remove(LAST_FILTER_PLAYER_KEY);
            prefs.remove(LAST_FILTER_WINS_KEY);
            prefs.remove(LAST_GAMES_SCROLL_KEY);
            prefs.flush();
        } catch (Exception ignored) {
        }
    }

    private void loadPgnFile(File selected) throws Exception {
        PgnHolder holder = new PgnHolder(selected.getAbsolutePath());
        holder.loadPgn();
        games = new ArrayList<>(holder.getGames());
        currentFile = selected;
        setTitle("Java Chess PGN Viewer — " + selected.getName());
        refreshGameList();
        if (games.isEmpty()) {
            status.setText("No games were found in that PGN file.");
        } else {
            status.setText("Loaded " + games.size() + " game(s) from " + selected.getName());
        }
    }

    private void openFilterDialog() {
        Set<String> names = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (Game game : games) {
            String white = playerName(game, true);
            String black = playerName(game, false);
            if (!white.isBlank()) names.add(white);
            if (!black.isBlank()) names.add(black);
        }

        JComboBox<String> playerBox = new JComboBox<>(names.toArray(new String[0]));
        if (filterPlayer != null && names.contains(filterPlayer)) playerBox.setSelectedItem(filterPlayer);
        JComboBox<String> outcomeBox = new JComboBox<>(new String[]{"Player wins", "Player loses"});
        outcomeBox.setSelectedItem(filterPlayerWins ? "Player wins" : "Player loses");

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.add(new JLabel("Player:"));
        panel.add(playerBox);
        panel.add(new JLabel("Result:"));
        panel.add(outcomeBox);

        int choice = JOptionPane.showConfirmDialog(this, panel, "Filter Games",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION || playerBox.getSelectedItem() == null) return;

        filterPlayer = playerBox.getSelectedItem().toString();
        filterPlayerWins = "Player wins".equals(outcomeBox.getSelectedItem());
        refreshGameList();
        if (visibleGames.isEmpty()) {
            status.setText("No games match the filter.");
        } else {
            status.setText("Showing " + visibleGames.size() + " of " + games.size() +
                    " game(s) — " + filterPlayer + " " + (filterPlayerWins ? "wins" : "loses"));
        }
    }

    private void clearFilter() {
        filterPlayer = null;
        refreshGameList();
        status.setText("Showing all " + games.size() + " game(s).");
    }

    private boolean matchesFilter(Game game) {
        if (filterPlayer == null) return true;
        String white = playerName(game, true);
        String black = playerName(game, false);
        boolean asWhite = filterPlayer.equalsIgnoreCase(white);
        boolean asBlack = filterPlayer.equalsIgnoreCase(black);
        if (!asWhite && !asBlack) return false;

        GameResult result = game.getResult();
        if (filterPlayerWins) {
            return (asWhite && result == GameResult.WHITE_WON) ||
                   (asBlack && result == GameResult.BLACK_WON);
        }
        return (asWhite && result == GameResult.BLACK_WON) ||
               (asBlack && result == GameResult.WHITE_WON);
    }

    private void refreshGameList() {
        gameModel.clear();
        visibleGames.clear();
        for (int i = 0; i < games.size(); i++) {
            Game game = games.get(i);
            if (!matchesFilter(game)) continue;
            visibleGames.add(game);
            gameModel.addElement((i + 1) + ". " + playerName(game, true) + " - " +
                    playerName(game, false) + "  (" + safe(game.getResult()) + ")");
        }

        filter.setText(filterPlayer == null ? "Filter..." : "Filter (active)");

        if (visibleGames.isEmpty()) {
            clearGame();
        } else {
            int previousSelection = gameList.getSelectedIndex();
            gameList.setSelectedIndex(0);
            if (gameList.getSelectedIndex() == previousSelection) {
                loadGame(visibleGames.get(0));
            }
        }
    }

    private String playerName(Game game, boolean white) {
        try {
            String name = white ? game.getWhitePlayer().getName() : game.getBlackPlayer().getName();
            if (name == null || name.isBlank()) return white ? "White" : "Black";
            return name;
        } catch (Exception ignored) {
            return white ? "White" : "Black";
        }
    }

    private String safe(Object value) {
        return value == null ? "*" : value.toString();
    }

    private void loadGame(Game game) {
        if (game == null) return;
        try {
            game.loadMoveText();
            MoveList moves = game.getHalfMoves();

            Board board = new Board();
            String startFen = moves.getStartFen();
            if (startFen != null && !startFen.isBlank()) board.loadFromFen(startFen);

            List<String> fens = new ArrayList<>();
            List<String> notations = new ArrayList<>();
            fens.add(board.getFen());

            String[] san = moves.toSanArray();
            int moveIndex = 0;
            for (Move move : moves) {
                board.doMove(move);
                fens.add(board.getFen());
                notations.add(moveIndex < san.length ? san[moveIndex] : move.toString());
                moveIndex++;
            }

            positions = fens;
            sanMoves = notations;
            currentPly = 0;
            moveModel.clear();
            for (int i = 0; i < sanMoves.size(); i++) {
                String prefix = (i % 2 == 0) ? ((i / 2 + 1) + ". ") : "";
                moveModel.addElement(prefix + sanMoves.get(i));
            }

            gameInfo.setText("<html><b>" + playerName(game, true) + " vs " +
        playerName(game, false) + "</b><br>Result: " +
        safe(game.getResult()) + "</html>");
            goTo(0);
        } catch (Exception ex) {
            clearGame();
            JOptionPane.showMessageDialog(this, "Could not load this game:\n" + ex.getMessage(),
                    "Game Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearGame() {
        positions = List.of();
        sanMoves = List.of();
        moveModel.clear();
        currentPly = 0;
        boardPanel.setFen(null);
        gameInfo.setText("No game selected");
        updateControls();
    }

    private void goTo(int ply) {
        if (positions.isEmpty()) return;
        currentPly = Math.max(0, Math.min(ply, positions.size() - 1));
        boardPanel.setFen(positions.get(currentPly));
        if (currentPly == 0) {
            moveList.clearSelection();
            status.setText("Starting position");
        } else {
            moveList.setSelectedIndex(currentPly - 1);
            moveList.ensureIndexIsVisible(currentPly - 1);
            status.setText("Move " + ((currentPly + 1) / 2) +
                    (currentPly % 2 == 1 ? " — White" : " — Black") +
                    " played: " + sanMoves.get(currentPly - 1));
        }
        updateControls();
    }

    private void updateControls() {
        previous.setEnabled(!positions.isEmpty() && currentPly > 0);
        next.setEnabled(!positions.isEmpty() && currentPly < positions.size() - 1);
        filter.setEnabled(!games.isEmpty());
        clearFilter.setEnabled(filterPlayer != null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChessPgnViewer().setVisible(true));
    }

    private static class BoardPanel extends JPanel {
        private String fen;
        private boolean flipped;

        BoardPanel() {
            setPreferredSize(new Dimension(600, 600));
            setBackground(new Color(35, 38, 42));
        }

        void setFen(String fen) {
            this.fen = fen;
            repaint();
        }

        void flip() {
            flipped = !flipped;
            repaint();
        }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boardSize = Math.min(getWidth(), getHeight()) - 34;
            int x0 = (getWidth() - boardSize) / 2;
            int y0 = (getHeight() - boardSize) / 2;
            int cell = boardSize / 8;
            String[][] squares = parseFen(fen);

            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    int x = x0 + col * cell;
                    int y = y0 + row * cell;
                    g2.setColor((row + col) % 2 == 0
                            ? new Color(240, 217, 181) : new Color(181, 136, 99));
                    g2.fillRect(x, y, cell, cell);

                    int boardRow = flipped ? 7 - row : row;
                    int boardCol = flipped ? 7 - col : col;
                    String piece = squares[boardRow][boardCol];
                    if (!piece.isEmpty()) {
                        g2.setFont(new Font("Serif", Font.PLAIN, (int)(cell * 0.78)));
                        g2.setColor(piece.equals(piece.toUpperCase())
                                ? new Color(255, 255, 248) : new Color(25, 25, 25));
                        String symbol = symbol(piece);
                        FontMetrics fm = g2.getFontMetrics();
                        int tx = x + (cell - fm.stringWidth(symbol)) / 2;
                        int ty = y + (cell - fm.getHeight()) / 2 + fm.getAscent();
                        g2.drawString(symbol, tx, ty);
                    }
                }
            }

            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            for (int i = 0; i < 8; i++) {
                int rank = flipped ? (i + 1) : (8 - i);
                char file = (char) ('a' + (flipped ? (7 - i) : i));
                g2.setColor(new Color(45, 45, 45));
                g2.drawString(String.valueOf(rank), x0 - 15, y0 + i * cell + 15);
                g2.drawString(String.valueOf(file), x0 + i * cell + cell - 10, y0 + boardSize + 14);
            }
            g2.dispose();
        }

        private String symbol(String p) {
            return switch (p) {
                case "K" -> "♔"; case "Q" -> "♕"; case "R" -> "♖";
                case "B" -> "♗"; case "N" -> "♘"; case "P" -> "♙";
                case "k" -> "♚"; case "q" -> "♛"; case "r" -> "♜";
                case "b" -> "♝"; case "n" -> "♞"; case "p" -> "♟";
                default -> "";
            };
        }

        private String[][] parseFen(String fen) {
            String[][] result = new String[8][8];
            for (int r = 0; r < 8; r++) for (int c = 0; c < 8; c++) result[r][c] = "";
            if (fen == null || fen.isBlank()) return result;

            String[] fields = fen.split(" ");
            String[] ranks = fields[0].split("/");
            for (int r = 0; r < Math.min(8, ranks.length); r++) {
                int c = 0;
                for (char ch : ranks[r].toCharArray()) {
                    if (Character.isDigit(ch)) c += Character.digit(ch, 10);
                    else if (c < 8) result[r][c++] = String.valueOf(ch);
                }
            }
            return result;
        }
    }
}