public class Tetris {
    MyBoundedGrid<Block> grid;
    BlockDisplay display;

    public Tetris()
    {
        grid = new MyBoundedGrid<Block>(20, 10);
        display = new BlockDisplay(grid);
        display.setTitle("Tetris");
        display.showBlocks();
    }
}
