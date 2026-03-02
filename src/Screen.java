class Screen {
    private final int screenId;
    private final int rows;
    private final int cols;

    public Screen(int screenId, int rows, int cols) {
        this.screenId = screenId;
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getScreenId() { return screenId; }
}