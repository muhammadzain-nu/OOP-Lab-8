package Tasks;

interface Login {
    void login();
    void logout();
}

class Student implements Login {
    @Override
    public void login() {
        System.out.println("Student logged in");
    }

    @Override
    public void logout() {
        System.out.println("Student logged out");
    }
}

class Instructor implements Login {
    @Override
    public void login() {
        System.out.println("Instructor logged in");
    }

    @Override
    public void logout() {
        System.out.println("Instructor logged out");
    }

    public void uploadCourse() {
        System.out.println("Course uploaded");
    }
}

class Main {
    public static void main(String[] args) {

        Login u1 = new Student();
        Login u2 = new Instructor();

        u1.login();
        u2.login();

        Instructor inst = (Instructor) u2;
        inst.uploadCourse();

        u1.logout();
        u2.logout();
    }
}