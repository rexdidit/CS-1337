package Practice;

public class User {
  private String name;
  private String email;
  private int rating;


  // Defailt Constructor
  public User(){
    this.name = "Unknown";
    this.email = "unknown@unknown.com";
    this.rating = 3;
  }

  // Parameterized Constructor
  public User(String name, String email, int rating)
  {
    this.name = name;
    this.email = email;
    this.rating = rating;

  }

  // Getters
  public void getName(String name)
  {
      this.name = name;
  }

  public void getEmail(String email)
  {
    this.email = email;
  }

  public void getRating(int rating){
    this.rating = rating;
  }

  // Setters
  public String setName()
  {
    return name;
  }

  public String setEmail()
  {
    return email;

  }

  public int setRating()
  {

    if(rating < 1  && rating > 5)
      {
        throw new IllegalArgumentException("Ratinng must be between 1 and 5");
      }
    
  }

  public String toString()
  {
    return "Name: " + name + "\nemail: " + email + "\nrating: " + rating;
  }

}
