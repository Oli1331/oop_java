package nsu.lab.markdown.entity;

import java.util.Objects;

/** An image with alternative text. */
public class Image extends Element {
    private final String alternativeText;
    private final String pathToImage;

    public Image(String alternativeText, String pathToImage) {
        this.alternativeText = alternativeText;
        this.pathToImage = pathToImage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Image image = (Image) o;
        return Objects.equals(alternativeText, image.alternativeText)
                && Objects.equals(pathToImage, image.pathToImage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alternativeText, pathToImage);
    }

    @Override
    public String toString() {
        return "![" + alternativeText + ']' + '(' + pathToImage + ')' + '\n';
    }
}
