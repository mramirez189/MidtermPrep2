package a;

import java.util.*;

public class DuckAdapter implements Turkey {
	Duck duk;
	public DuckAdapter(Duck dk) {
		duk = dk;
	}
	public String gobble() {
		return duk.quack();
	}
}