package waffles.utils.dacs.utilities.files;

import waffles.utils.tools.patterns.properties.Immutable;

/**
 * A {@code FileAccessor} defines its own {@code FileAccess}.
 *
 * @author Waffles
 * @since Dec 31, 2026
 * @version 1.1
 *
 * 
 * @see Immutable
 */
public interface FileAccessor extends Immutable
{
	/**
	 * A {@code Mutable FileAccessor} can change its own access.
	 *
	 * @author Waffles
	 * @since Dec 31, 2026
	 * @version 1.1
	 *
	 *
	 */
	public static interface Mutable extends FileAccessor, Immutable.Mutable
	{
		/**
		 * Changes the {@code FileAccess}.
		 * 
		 * @param acs  a file access
		 * 
		 * 
		 * @see FileAccess
		 */
		public abstract void setAccess(FileAccess acs);
	}
	
	/**
	 * Returns the {@code FileAccess}.
	 * 
	 * @return  a file access
	 * 
	 * 
	 * @see FileAccess
	 */
	public abstract FileAccess Access();
}