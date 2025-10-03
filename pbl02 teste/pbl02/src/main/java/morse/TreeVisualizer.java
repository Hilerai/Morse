package morse;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;


public class TreeVisualizer extends Pane {
    private final MorseTree tree;
    private final double radius = 18;
    private final double vGap = 60;

    public TreeVisualizer(MorseTree tree) {
        this.tree = tree;
        setPrefSize(800, 600);

        widthProperty().addListener((obs, o, n) -> update());
        heightProperty().addListener((obs, o, n) -> update());
        update();
    }

    public void update() {
        getChildren().clear();
        if (tree != null && !tree.isEmpty()) {
            MorseNode root = tree.getRoot();
            if (root != null) {
                display(root, getWidth() / 2.0, 40, getWidth() / 4.0);
            }
        }
    }

    private void display(MorseNode node, double x, double y, double hGap) {
        if (node == null) return;

        // desenha linhas pra filhos primeiro
        if (node.left != null) {
            double childX = x - hGap;
            double childY = y + vGap;
            Line l = new Line(x, y, childX, childY);
            getChildren().add(l);
            display(node.left, childX, childY, Math.max(10, hGap / 2.0));
        }

        if (node.right != null) {
            double childX = x + hGap;
            double childY = y + vGap;
            Line l = new Line(x, y, childX, childY);
            getChildren().add(l);
            display(node.right, childX, childY, Math.max(10, hGap / 2.0));
        }

        // círculo e texto
        Circle circle = new Circle(x, y, radius);
        circle.setFill(Color.LIGHTBLUE);
        circle.setStroke(Color.BLACK);
        getChildren().add(circle);

        String s = node.symbol == '\0' ? "" : String.valueOf(node.symbol);
        Text txt = new Text(x - 4, y + 4, s);
        getChildren().add(txt);
    }
}
