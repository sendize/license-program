package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
@javax.annotation.processing.Generated("gg.jte.TemplateEngine")
public final class JtelandingGenerated {
	public static final String JTE_NAME = "landing.jte";
	public static final int[] JTE_LINE_INFO = {21,21,21,21,21,21,21,21,21,21,21,21,21};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor) {
		jteOutput.writeContent("<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n    <title>Welcome</title>\n</head>\n\n<body>\n    <h1>Welcome</h1>\n    <p>Sign up to get started.</p>\n    <form method=\"post\" action=\"/signup\">\n        <label for=\"email\" style=\"color: red\"s>Email</label>\n        <input type=\"email\" id=\"email\" name=\"email\" required autofocus />\n        <label for=\"password\">Password</label>\n        <input type=\"password\" id=\"password\" name=\"password\" required />\n        <button type=\"submit\">Sign up</button>\n    </form>\n    <p>Already have an account? <a href=\"/login\">Log in</a></p>\n</body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		render(jteOutput, jteHtmlInterceptor);
	}
}
