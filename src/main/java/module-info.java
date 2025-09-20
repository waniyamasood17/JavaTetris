module Tetris {
    requires javafx.controls;
    requires javafx.fxml;

    //opens Tetris to javafx;
    exports OurTetrisGame;
    opens OurTetrisGame to javafx.graphics;
}