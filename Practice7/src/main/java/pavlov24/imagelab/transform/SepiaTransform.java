package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;

import java.awt.Color;
import java.util.Map;

/** Пример творческого эффекта: смешивает исходные цвета с оттенком сепии. */
public final class SepiaTransform extends AbstractImageTransform {
    public SepiaTransform() {
        super("creative", "Творческий эффект",
                "Сепия как смешивание RGB-каналов. Ползунок задаёт долю эффекта.",
                slider("amount", "Интенсивность сепии", 0, 1, 0.01, 1));
    }

    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        // TODO: вычислите яркость каждого пикселя, получите оттенок сепии и смешайте его
        // с исходными RGB-каналами по параметру amount (0 — исходник, 1 — полная сепия).

        double amount = parameters.get("amount");

        ImageData result = ImageData.createRgb(source.width(), source.height());

        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {

                Color color = new Color(source.argbAt(x, y));

                double brightness = 0.299 * color.getRed()
                                    + 0.587 * color.getGreen()
                                    + 0.114 * color.getBlue();

                int sepiaRed = ImageMatrices.clamp((int) Math.round(brightness * 1.15));
                int sepiaGreen = ImageMatrices.clamp((int) Math.round(brightness));
                int sepiaBlue = ImageMatrices.clamp((int) Math.round(brightness * 0.75));

                int red = mix(color.getRed(), sepiaRed, amount);
                int green = mix(color.getGreen(), sepiaGreen, amount);
                int blue = mix(color.getBlue(), sepiaBlue, amount);

                result.setArgb(x, y, new Color(red, green, blue).getRGB());
            }
        }

        return result;
    }

    private int mix(int original, int sepia, double amount) {
        return ImageMatrices.clamp((int) Math.round(original * (1 - amount) + sepia * amount));
    }
}
