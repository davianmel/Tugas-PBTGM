// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.5 - Soal 0
// Ket   : Dynamic method dispatch

class A {
    void callthis() {
        System.out.println("Inside Class A's Method!");
    }
}

class B extends A {
    void callthis() {
        System.out.println("Inside Class B's Method!");
    }
}

class C extends A {
    void callthis() {
        System.out.println("Inside Class C's Method!");
    }
}

class DynamicDispatch {
    public static void main(String args[]) {
        A a = new A();
        B b = new B();
        C c = new C();
        A ref;          // variable referensi bertipe superclass A

        ref = b;        // ref menunjuk object B
        ref.callthis(); // -> method milik B

        ref = c;        // ref menunjuk object C
        ref.callthis(); // -> method milik C

        ref = a;        // ref menunjuk object A
        ref.callthis(); // -> method milik A
    }
}
