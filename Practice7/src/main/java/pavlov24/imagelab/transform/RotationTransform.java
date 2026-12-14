package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;

import java.util.Map;

/** Поворачивает изображение вокруг центра обратным преобразованием координат. */
public final class RotationTransform extends AbstractImageTransform {
    public RotationTransform() {
        super("rotation", "Поворот",
                "Обратное преобразование координат вокруг центра; билинейная интерполяция заполняет промежуточные позиции.",
                slider("angle", "Угол поворота", -180, 180, 1, 0));
    }

    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        // TODO: прочитайте угол из parameters, для каждого выходного пикселя вычислите
        // исходные координаты обратной матрицей поворота и возьмите цвет с интерполяцией.

        double angle = Math.toRadians(parameters.get("angle"));
        int width = source.width();
        int height = source.height();

        ImageData result = ImageData.createRgb(width, height);

        // (x, y) = (cosa - sina)

        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        double centerX = (width - 1) / 2.0;
        double centerY = (height - 1) / 2.0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                double dx = x - centerX;
                double dy = y - centerY;

                double sourceX = cos * dx + sin * dy + centerX;
                double sourceY = -sin * dx + cos * dy + centerY;

                result.setArgb(x, y, ImageMatrices.bilinear(source, sourceX, sourceY));
            }
        }

        return result;
    }
}
