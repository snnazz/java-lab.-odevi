package model;

public class Officers extends LibraryPerson {

    // Constructor: MemberManager'daki getAllPeople ve getPersonById ile uyumlu
    public Officers(int id, String name, String lastName, String phone) {
        super(id, name, lastName, phone);
    }

    // Not: Email alanı LibraryPerson (üst sınıf) içerisinde tanımlı olduğu için
    // MemberManager içinde setEmail() kullanımı hata vermeyecektir.
}