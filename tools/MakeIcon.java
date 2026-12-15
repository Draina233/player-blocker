import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Turns a square source picture into the 512x512 PNG the mod ships with.
 *
 * Usage: java tools/MakeIcon.java <source-image> <output-png>
 *
 * Downscaling happens in halving steps rather than one big jump: a single
 * bicubic pass from 1254px straight to 512px aliases the pixel-art edges and
 * the scattered square particles, while halving keeps them readable.
 */
public final class MakeIcon {
    private static final int SIZE = 512;

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("usage: MakeIcon <source-image> <output-png>");
            System.exit(1);
        }

        BufferedImage current = ImageIO.read(new File(args[0]));
        if (current == null) {
            throw new IllegalArgumentException("not a readable image: " + args[0]);
        }
        if (current.getWidth() != current.getHeight()) {
            System.err.printf("warning: source is %dx%d, not square; it will be squashed%n",
                    current.getWidth(), current.getHeight());
        }

        while (current.getWidth() > SIZE * 2) {
            current = resize(current, current.getWidth() / 2);
        }
        BufferedImage out = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.drawImage(current, 0, 0, SIZE, SIZE, null);
        g.dispose();

        File target = new File(args[1]);
        File parent = target.getParentFile();
        if (parent != null) {
            parent.mkdirs();
        }
        ImageIO.write(out, "png", target);
        System.out.printf("wrote %s (%dx%d, %d bytes)%n",
                target.getPath(), SIZE, SIZE, target.length());
    }

    private static BufferedImage resize(BufferedImage source, int side) {
        BufferedImage step = new BufferedImage(side, side, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = step.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(source, 0, 0, side, side, null);
        g.dispose();
        return step;
    }
}
