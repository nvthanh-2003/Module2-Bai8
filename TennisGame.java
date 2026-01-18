public class TennisGame {
    public static final int SCORE_ZERO = 0;
    public static final int SCORE_FIFTEEN = 1;
    public static final int SCORE_THIRTY = 2;
    public static final int SCORE_FORTY = 3;

    public static String getScore(String player1Name, String player2Name, int player1Score, int player2Score) {
        if (player1Score == player2Score) {
            return getTieScoreDisplay(player1Score);
        }

        if (player1Score >= 4 || player2Score >= 4) {
            return getEndGameScoreDisplay(player1Score, player2Score);
        }

        return getNormalScoreDisplay(player1Score) + "-" + getNormalScoreDisplay(player2Score);
    }

    private static String getTieScoreDisplay(int score) {
        switch (score) {
            case SCORE_ZERO: return "Love-All";
            case SCORE_FIFTEEN: return "Fifteen-All";
            case SCORE_THIRTY: return "Thirty-All";
            case SCORE_FORTY: return "Forty-All";
            default: return "Deuce";
        }
    }

    private static String getEndGameScoreDisplay(int score1, int score2) {
        int scoreDifference = score1 - score2;
        if (scoreDifference == 1) return "Advantage player1";
        if (scoreDifference == -1) return "Advantage player2";
        if (scoreDifference >= 2) return "Win for player1";
        return "Win for player2";
    }

    private static String getNormalScoreDisplay(int score) {
        switch (score) {
            case SCORE_ZERO: return "Love";
            case SCORE_FIFTEEN: return "Fifteen";
            case SCORE_THIRTY: return "Thirty";
            case SCORE_FORTY: return "Forty";
            default: return "";
        }
    }
}
