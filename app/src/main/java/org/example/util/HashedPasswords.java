package org.example.util;

import org.mindrot.jbcrypt.BCrypt;

public class HashedPasswords {
    public static String generateHashPass(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }
}
