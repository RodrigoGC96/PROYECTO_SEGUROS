package temporal;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerarHash {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println(encoder.encode("rodrigo"));
        System.out.println(encoder.encode("raul"));
        System.out.println(encoder.encode("ana"));
        System.out.println(encoder.encode("lucia"));
        System.out.println(encoder.encode("juan"));
        System.out.println(encoder.encode("pablo"));
        System.out.println(encoder.encode("samuel"));
        System.out.println(encoder.encode("luis"));
    }

}
