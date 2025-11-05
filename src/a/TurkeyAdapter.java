package a;

public class TurkeyAdapter implements Duck {
	Turkey tky;
	public TurkeyAdapter(Turkey tk) {
		tky = tk;
	}
	public String quack() {
		return tky.gobble();
	}
}
