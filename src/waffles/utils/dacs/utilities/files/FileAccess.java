package waffles.utils.dacs.utilities.files;

/**
 * A {@code FileAccess} defines an operation for a {@code File}.
 *
 * @author Waffles
 * @since Dec 31, 2026
 * @version 1.1
 */
public enum FileAccess
{
	/**
	 * Create a new {@code File}.
	 */
	CREATE,
	/**
	 * Check for a {@code File}.
	 */
	CHECK,
	/**
	 * Writes to a {@¢ode File}.
	 */
	WRITE,
	/**
	 * Reads from a {@code File}.
	 */
	READ;
}