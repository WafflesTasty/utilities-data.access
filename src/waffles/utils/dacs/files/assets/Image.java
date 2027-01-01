package waffles.utils.dacs.files.assets;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

import waffles.utils.dacs.File;
import waffles.utils.dacs.files.assets.readers.BufferedImageReader;
import waffles.utils.dacs.files.assets.writers.ImageWriter;
import waffles.utils.dacs.utilities.color.Color;
import waffles.utils.dacs.utilities.color.Colors;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid2D;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.sets.indexed.array.set.ByteSet;

/**
 * An {@code Image} manages a {@code .png} file as a {@code ByteSet} object.
 * 
 * @author Waffles
 * @since Sep 23, 2016
 * @version 1.1
 * 
 * 
 * @see HyperCuboid2D
 * @see ByteSet
 */
public class Image implements HyperCuboid2D, ByteSet
{
	/**
	 * Creates an {@code Image} from a {@code ByteBuffer}.
	 * 
	 * @param d  a data buffer
	 * @param w  an image width
	 * @param h  an image height
	 * @return   an image
	 * 
	 * 
	 * @see ByteBuffer
	 * @see Image
	 */
	public static Image create(ByteBuffer d, int w, int h)
	{
		int idx = 0;
		Image img = new Image(w, h);
		IntBuffer b = d.asIntBuffer();
		for(int r = 0; r < w; r++)
		{
			for(int c = 0; c < h; c++)
			{
				if(b.hasRemaining())
				{
					Color col = Colors.fromsRGB(b.get());
					img.set(col, r, c);
				}
				else
				{
					return img;
				}
			}
		}
		
		return img;
	}
	
	
	private Graphics2D gfx;
	private BufferedImage src;
	
	/**
	 * Creates a new {@code Image}.
	 * 
	 * @param file  a file
	 * 
	 * 
	 * @see File
	 */
	public Image(File file)
	{
		this(new BufferedImageReader().read(file));
	}
	
	/**
	 * Creates a new {@code Image}.
	 * 
	 * @param w  an image width
	 * @param h  an image height
	 */
	public Image(int w, int h)
	{
		this(new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB));
	}
	
	/**
	 * Creates a new {@code Image}.
	 * 
	 * @param s  a source image
	 * 
	 * 
	 * @see BufferedImage
	 */
	public Image(BufferedImage s)
	{
		src = s;
	}
	
	/**
	 * Returns a {@code BufferedImage}.
	 * 
	 * @return  a source image
	 * 
	 * 
	 * @see BufferedImage
	 */
	public BufferedImage Buffer()
	{
		return src;
	}
	
	/**
	 * Returns a {@code Graphics2D}.
	 * 
	 * @return  a graphics object
	 * 
	 * 
	 * @see Graphics2D
	 */
	public Graphics2D Graphics()
	{
		if(gfx == null)
		{
			gfx = src.createGraphics();
		}
		
		return gfx;
	}
	
	
	/**
	 * Saves the {@code Image} to file.
	 * 
	 * @param file  a file
	 * 
	 * 
	 * @see File
	 */
	public void save(File file)
	{
		new ImageWriter().write(this, file);
	}
	
	/**
	 * Changes a pixel in the {@code Image}.
	 * 
	 * @param c  a pixel color
	 * @param x  a pixel x-coordinate
	 * @param y  a pixel y-coordinate
	 * 
	 * 
	 * @see Color
	 */
	public void set(Color c, int x, int y)
	{
		set(c, x, y, 1, 1);
	}

	/**
	 * Changes a rectangle in the {@code Image}.
	 * 
	 * @param c  a pixel color
	 * @param x  a rectangle x-coordinate
	 * @param y  a rectangle y-coordinate
	 * @param w  a rectangle width
	 * @param h  a rectangle height
	 * 
	 * 
	 * @see Color
	 */
	public void set(Color c, int x, int y, int w, int h)
	{
		Graphics().setColor(c.Java());
		Graphics().fillRect(x, y, w, h);
	}
		
	
	/**
	 * Returns a pixel in the {@code Image}.
	 * 
	 * @param x  a pixel x-coordinate
	 * @param y  a pixel y-coordinate
	 * @return   a pixel color
	 * 
	 * 
	 * @see Color
	 */
	public Color get(int x, int y)
	{
		return Colors.from(new java.awt.Color(src.getRGB(x, y), true));
	}
	
	/**
	 * Fills the {@code Image} in a color.
	 * 
	 * @param c  a pixel color
	 * 
	 * 
	 * @see Color
	 */
	public void fill(Color c)
	{
		set(c, 0, 0, (int) Width(), (int) Height());
	}
	

	@Override
	public byte[] Array()
	{
		DataBuffer b = src.getRaster().getDataBuffer();
		return ((DataBufferByte) b).getData();
	}
	
	@Override
	public int[] Dimensions()
	{
		int w = (int) Width();
		int h = (int) Height();
		
		return new int[]{w, h};
	}

	@Override
	public Point Origin()
	{
		return new Point(X(), Y(), 1f);
	}
	
	@Override
	public float Height()
	{
		return src.getHeight();
	}
	
	@Override
	public float Width()
	{
		return src.getWidth();
	}
	
	@Override
	public Arrow Scale()
	{
		return new Arrow(Width(), Height());
	}
	
	@Override
	public float X()
	{
		return Width() / 2;
	}
	
	@Override
	public float Y()
	{
		return Height() / 2;
	}
}