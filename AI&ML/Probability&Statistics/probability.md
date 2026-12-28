# **Probability**

## What is probability?
Probability tells us how likely an event is to happen.

For example:
- Will it rain tomorrow?
- What is the chance of getting heads when flipping a coin?
- What is the probability that a customer will purchase a product?
Probability always lies between 0 and 1.


- 0 = Never happens
- 0.5 = 50% chance
- 1 = Always happens

![alt text](image.png)

A dice has 6 possible outcomes: 1, 2, 3, 4, 5, 6.

What is the probability of getting an even number?

Favourable outcomes = 2, 4, 6 = 3

Total outcomes = 6
![alt text](image-1.png)


## Sample Space
Sample Space simply means the set of all possible outcomes of an experiment.

In simple words: Before performing an experiment, what are all the results that could possibly happen? That's the sample space.
### Coin toss
When you toss a coin, possible outcomes are:
\[
S = \{Head, Tail\}
\]

So, sample space has 2 outcomes.
###  Dice roll
When you roll a standard dice:
\[
S = \{1,2,3,4,5,6\}
\]

Sample space has 6 outcomes.
###  Tossing two coins
Suppose you toss two coins simultaneously.
\[
S = \{HH, HT, TH, TT\}
\]

There are 4 possible outcomes.
- HH = Both Heads
- HT = First Head, Second Tail
- TH = First Tail, Second Head
- TT = Both Tails

###  Sample Space vs Event
This is important.

Suppose you roll a dice.
- Sample Space = {1, 2, 3, 4, 5, 6}
- Event (getting an even number) = {2, 4, 6}
Remember:
- Sample Space = All possible outcomes.
- Event = The outcome(s) we are interested in.

- An Event is something that will always a subset of sample space.

## What is a set?
A set is simply a collection of distinct elements.

For example:
\[
S = \{1,2,3,4,5,6\}
\]

This is the sample space when rolling a dice.

An event is also a set:
\[
A = \{2,4,6\}
\]

Here, A represents getting an even number.

## Important set operations in probability
Let's consider:

S = {1,2,3,4,5,6}

A = {2,4,6} \quad \text{(Even numbers)}

B = {4,5,6} \quad \text{(Numbers greater than 3)}

### Union (A ∪ B)
Means A OR B.

All elements that belong to A, B, or both.

A U B = {2,4,5,6}

![alt text](image-4.png)

### Intersection (A ∩ B)
Means A AND B.

Elements common to both sets.

A ∩ B = {4,6}

![alt text](image-3.png)


### Complement (Aᶜ)
Means NOT A.

All elements in the sample space that are NOT in A.

A^c = {1,3,5}

![alt text](image-2.png)

### Difference (A − B)
Elements that belong to A but NOT B.

A-B = {2}

E. Subset (A ⊆ S)
A is a subset of S if every element of A is also present in S.

For example:

{2,4,6} subseteq {1,2,3,4,5,6}

## How does this connect to probability?
Here is the important part.

For equally likely outcomes:

P(A)= |A|/|S|


Where:
- |A| = Number of elements in event A.
- |S| = Number of elements in sample space.
For our dice example:

P(A)=3/6=0.5


Probability of getting an even number is 50%.

## Important formula: Addition rule
When we want A OR B:

P(A U B)=P(A)+P(B)-P(A ∩ B)

Why subtract the intersection? Because common outcomes were counted twice.

Using our example:

P(A)=3/6

P(B)=3/6

P(A ∩ B)=2/6

Therefore:

P(AUB)=3/6+3/6-2/6=4/6


## Null Set
Null set (Empty Set) is a set that contains no elements.

It is represented by:
![alt text](image-5.png)

1. Simple example
Suppose we roll a standard dice.

Sample space:

S={1,2,3,4,5,6}


Now define an event:

A = Getting a number greater than 6.

There is no possible outcome satisfying this condition.

Therefore:

A=emptyset


This is called a null set.
2. Another example: Intersection
Suppose:

A={1,2,3}


B={4,5,6}

There are no common elements.

A ∩ B= emptyset


## Null set vs Zero
Null set	            Zero
Contains no elements	A number
Symbol: ∅	            Symbol: 0
Number of elements = 0	Value = 0
