class Hemanth {
    void show() {
        System.out.println("Name:Hemanth");
    }
}

class Teja extends Hemanth {
    void show() {
        System.out.println("Name:Teja");
    }
}
class Uday extends Teja{
	void show(){
	super.display;
	System.out.println("Name:Uday");
	}
}

class SingleInheritance {
    public static void main(String[] args) {
        Hemanth h = new Uday() ;  
        h.show();
    }
}