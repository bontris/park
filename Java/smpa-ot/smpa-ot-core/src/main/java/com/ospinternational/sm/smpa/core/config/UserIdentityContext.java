package com.ospinternational.sm.smpa.core.config;

/**
 * R-02/R-04: portador por-request de la identidad del usuario autenticado.
 *
 * Lo rellena AuthenticateTokenFilter con el username (email) extraido del JWT ya
 * validado del header Authenticate, para que la capa de negocio pueda derivar la
 * organizacion del usuario en el servidor y forzar el filtrado, sin confiar en lo
 * que envie el cliente. Se limpia al terminar cada peticion.
 */
public final class UserIdentityContext {

	private static final ThreadLocal<String> USERNAME = new ThreadLocal<>();

	private UserIdentityContext() {
	}

	public static void setUsername(String username) {
		USERNAME.set(username);
	}

	public static String getUsername() {
		return USERNAME.get();
	}

	public static void clear() {
		USERNAME.remove();
	}
}
