package com.example.a25445.data

class UserRepository(private val userDAO: UserDAO) {


    suspend fun addUser(  email: String,
                          username: String,
                          password: String): Boolean{



        val existing = userDAO.findByUsername(username)

        if(existing != null){

            return false
        }

val salt = PasswordHasher.generateSalt()
val passwordHash = PasswordHasher.hash(password,salt)
val user = User(email = email,username=username,salt = salt,passwordHash = passwordHash)
        userDAO.insert(user)
        return true
    }
}