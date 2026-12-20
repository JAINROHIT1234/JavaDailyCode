ConCurrentModification Exception when we try to change the list or set while iterating.



Fail fast and Fail safe



#### Fail fast : If you try to change or modify like add()/remove() while collection is being iterating(Structural Changes) , it will an Exception.



Most of the collections are fail fast , they do not allow to do structural changes while iterating, fail fast means its immediately fails , as soon as its sees the structural changes.



Its works on the modCount and Expectedmodcount , if it matches then execute further otherwise it found something changes in both then it gives error .



Concurrent means at the same time ,trying to change while  iterating 



By the help of Iterator Interface , we got the functionality remove while iterating , remove() method remove that element which is return by the next() methods.



we can apply set method() in the list while iterating because it does not change the structure of list , and modcount remain same as well that's why we are able to do this. 



#### Fail safe : Those collection which do not throw any Exception while iterating  or even the structure is being modified are came under fail safe condition.

Example :- CopyOnWriteArrayList , ConCurrentHashamp









