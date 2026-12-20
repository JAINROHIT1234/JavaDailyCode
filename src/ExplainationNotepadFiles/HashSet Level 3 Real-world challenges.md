Level 3: Real-world challenges of LinkedList



Q7. Music Playlist Application



Imagine you're developing a music playlist.



Initially:

Song A, Song B, Song C





Implement the following operations:

1\. Add a song at the beginning.

2\. Add a song at the end.

3\. Remove the currently playing first song.

4\. Display the next song.

5\. Display the previous song (if available).

6\. Display the complete playlist.

Hint: Use addFirst(), addLast(), removeFirst(), getFirst(), and getLast() where appropriate. You'll need to maintain a current song position for previous/next navigation.



Q8. Browser History Management



Imagine you're building a simple browser history system.



Initially, your history is empty.



Perform these operations:

1\. Visit Google.

2\. Visit YouTube.

3\. Visit GitHub.

4\. Visit LinkedIn.

5\. Display all visited websites.

6\. Remove the most recently visited website.

7\. Display the updated history.

8\. Check whether GitHub exists in the history.

Hint: add(), getLast(), removeLast(), contains()





## **Practice Questions of HashSet**





Q6. Find Unique Elements



Do Sets banao:

set1 = \[10, 20, 30, 40]

set2 = \[30, 40, 50, 60]





Task:



Dono Sets ko combine karo, lekin common elements ko remove kar do.



Expected result:

\[10, 20, 50, 60]





Hint: addAll() and removeAll().



Q7. Remove Elements Greater Than 50



Ek HashSet banao:

Set<Integer> numbers = new HashSet<>();



numbers.add(10);

numbers.add(25);

numbers.add(50);

numbers.add(65);

numbers.add(80);

numbers.add(90);





Task:

\- 50 se greater elements remove karo.

\- Remaining elements display karo.

Hint: removeIf() method use kar sakte ho.



Level 3: Advanced / Real-world

Q8. Student Registration System



Imagine you're developing a student registration application.



Create a HashSet that stores student IDs.



Task:

1\. Register 5 students.

2\. If a student ID already exists, display Student Already Registered.

3\. Otherwise, display Registration Successful.

4\. Display the total number of registered students.



Q9. Employee Management Using HashSet



Create an Employee class containing:

int id;

String name;





Task:

1\. Create a HashSet of Employee objects.

2\. Add these employees:

&#x20;  - Employee(101, "Rohit")

&#x20;  - Employee(102, "Aman")

&#x20;  - Employee(101, "Rohit")

3\. Override hashCode() and equals().

4\. Prevent employees with duplicate IDs.

5\. Display the final employee count.

This question will test your understanding of custom objects and HashSet's internal working.



Q10. Find Duplicate Elements in a List



Create an ArrayList:

10, 20, 30, 40, 20, 50, 10, 60, 30





Task:

\- Find which elements are duplicated.

\- Store duplicate elements in another HashSet.

\- Display only duplicate elements.

Hint: Use two HashSets:

\- One to track visited elements.

\- Another to store duplicates.

