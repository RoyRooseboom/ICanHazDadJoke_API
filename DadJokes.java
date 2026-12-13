public class DadJokes {
	public static void main(String[] args) throws Exception {
		ProcessBuilder process = new ProcessBuilder(
			"curl",
			"https://icanhazdadjoke.com"
		);

		process.inheritIO();
		Process p = process.start();
		p.waitFor();

		System.out.println();
	}
}
