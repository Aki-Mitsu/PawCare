<h1 align = "center">🐈‍⬛ PawCare 🐈‍⬛	</h1>
<h3 align = "center">🐾	Paw Pals 🐾	</h3>
<p align = "center">
  <b> CS 2105 
  </b>
</p>
<table align="center">
  <tr>
    <td align="center">
      <img src="https://avatars.githubusercontent.com/u/189685067?v=4" width="150"><br>
      Aguila, Al John M.
    </td>
    <td align="center">
      <img src="https://avatars.githubusercontent.com/u/191365207?v=4" width="150"><br>
      Casanova, Mickhael
    </td>
    <td align="center">
      <img src="https://avatars.githubusercontent.com/u/191188359?v=4" width="150"><br>
      Torririt, Shawn Janxent
    </td>
  </tr>
</table>

## 🐾 Description/Overview 🐾
`PawCare` is a simple Java console application that helps users manage their pets by storing details such as name, age, and type. The system allows users to register or log in, add pets, view their list of pets, and remove them when needed. Each pet type (Dog, Cat, Rabbit, Hamster) has its own care tips, making the program interactive and educational.

All user and pet data is saved locally, allowing users to return and manage their pets anytime.

##  🐾 Object-oriented Principles 🐾
### 🔑 A. Encapsulation
Encapsulation is applied through private fields in the `User` and `Pet` classes. Usernames, passwords, pet names, and ages are all stored privately, and access is provided through getter methods or dedicated methods such as `displayDetails()`. This protects sensitive data and ensures that it cannot be modified directly.

### 📝 B. Abstraction
Abstraction is achieved through the abstract `Pet` class and handler classes like `FileHandler`. `Pet` defines abstract methods that each pet subclass implements differently, while `FileHandler` abstracts file operations so that other parts of the program do not need to manage file I/O directly. This keeps the main program logic clean and focused.


### 🩸 C. Inheritance
Inheritance is demonstrated in the pet hierarchy. `Dog`, `Cat`, `Rabbit`, and `Hamster` all inherit from `Pet`, sharing common attributes such as name and age, as well as methods like `displayDetails()` and `toString()`. Subclasses override methods to provide care instructions specific to their type, allowing easy extension without rewriting existing code.

### 🧲 D. Polymorphism
Polymorphism allows the program to dynamically handle pets of different types. `PetManager` can work with any object of type `Pet`, and calls to methods such as `displayDetails()` or `getFeedingTip()` automatically execute the correct subclass implementation at runtime. This makes the program flexible and scalable.

## 🐾 Project Structure 🐾
```
📁  src/
├── 📁	data/
|    ├── 🐈‍⬛ FileHandler.java  
|    ├── 📁 user_data
|    └── 📁	 pets_data
├── 📁 model/
|    ├── 🐈‍⬛ User.java
|    ├── 🐈‍⬛ Pet.java
|    ├── 🐈‍⬛ Cat.java
|    ├── 🐈‍⬛ Dog.java
|    ├── 🐈‍⬛ Hamster.java
|    └── 🐈‍⬛ Rabbit.java
├── 📁 PawCare/
|    └── 🐈‍⬛ PawCare.java
└── 📁 system/
    ├── 🐈‍⬛ AuthService.java
    └── 🐈‍⬛ PetManager.java
    
```
- `PawCare.java` — Entry point of the program; contains the main method and handles user interactions.
- `FileHandler.java` —  Handles file creation, reading, writing, and storing user/pet data.
- `User.java` - Represents the user model.
- `Pet.java, Cat.java, Dog.java, Hamster.java, Rabbit.java` —  Represent the pet models and their specific types.
- `AuthService.java` —  Manages user authentication (login/register).
- `PetManager.java` —  Manages user authentication (login/register).

##  🐾 How to Run the Program  🐾
Open your terminal in and run:

#### 1. Clone the Repistory
```
git clone https://github.com/shirokase/PawCare.git
```
#### 2. Navigate to the PawCare folder
```
cd pawcare
```
#### 3. Compile the Java program
```
javac -d bin src/**/*.java
```
#### 4. Run the Java program
```
java -cp bin PawCare.PawCare
```
## 🐾 Sample Output  🐾
```
=================================
|       Welcome to PawCare      |
=================================
|       Choose option:          |
|                               |
|       1. Login                |
|       2. Register             |
|                               |
=================================
2

===== Register New Account ======
Choose Username: Shiro
Choose Password: ayase27
Account registered successfully!
=================================
|           Menu                |
=================================
|                               |
|       1. Add Pet              |
|       2. View Pets            |
|       3. Remove Pet           |
|       4. Save & Exit          |
|                               |
=================================
Enter choice: 1
=================================
|          Select Paw Type:     |
=================================
|                               |
|       1. Dog                  |
|       2. Cat                  |
|       3. Rabbit               |
|       4. Hamster              |
|                               |
=================================
Enter choice (1-4): 1
Pet Name: Yuki
Pet Age: 3
=================================
 Pet added!

============================ Pet Care Details =============================
 Name: Yuki
 Age: 3
 Feeding Tip: Feed dogs twice a day with balanced protein-rich meals.
 Exercise Tip: Walk your dog at least 30 minutes daily.
 Grooming Tip: Brush your dog?s fur weekly to avoid shedding.
===========================================================================
=================================
|           Menu                |
=================================
|                               |
|       1. Add Pet              |
|       2. View Pets            |
|       3. Remove Pet           |
|       4. Save & Exit          |
|                               |
=================================
Enter choice: 4
Data saved. Goodbye Shiro!
=================================

```


##  🐾 Contributors 🐾
<div align="center">

<table border="1" cellspacing="5" cellpadding="10">
    <tr>
        <th>PawPals</th>
        <th>Name</th>
    </tr>

<tr>
        <td>
            <img src="https://avatars.githubusercontent.com/u/189685067?v=4" width="150">
        </td>
        <td>
            <strong>Aguila, Al John M.</strong><br>
            <a href="https://github.com/shirokase" target="_blank">
                <div align = "center"> <img src="https://logos-world.net/wp-content/uploads/2020/11/GitHub-Symbol.png" height="25" width="50" alt="shirokase GitHub"> </div>
            </a>
        </td>
    </tr>

<tr>
        <td>
            <img src="https://avatars.githubusercontent.com/u/191365207?v=4" width="150">
        </td>
        <td>
            <strong>Casanova, Mickhael</strong><br>
            <a href="https://github.com/akimits25" target="_blank">
                <div align = "center"> <img src="https://logos-world.net/wp-content/uploads/2020/11/GitHub-Symbol.png" height="25" width="50" alt="akimits25 GitHub"> </div>
            </a>
        </td>
    </tr>

<tr>
        <td>
            <img src="https://avatars.githubusercontent.com/u/191188359?v=4" width="150">
        </td>
        <td>
            <strong>Torririt, Shawn Janxent</strong><br>
            <a href="https://github.com/shawnjanxent" target="_blank">
                <div align = "center"> <img src="https://logos-world.net/wp-content/uploads/2020/11/GitHub-Symbol.png" height="25" width="50" alt="shawnjanxent GitHub"> </div>
            </a>
        </td>
    </tr>

</table>

</div>


##  🐾 Acknowledgment 🐾
We would like to give our sincere thanks to everyone who supported us while working on this project.

To our instructor, <b>Ma’am Fatima Marie Agdon</b>, we would like to express our appreciation for teaching us Object-Oriented Programming and for guiding us throughout this project. Your support helped us better understand and apply the concepts we used.

We are also grateful to our families, friends, and classmates for their support, encouragement, and patience.

Lastly, thank you to each member of the group for the teamwork and effort that made this project possible.
