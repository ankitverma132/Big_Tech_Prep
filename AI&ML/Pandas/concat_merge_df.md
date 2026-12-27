# **Concatenate & Merge DataFrames (JOINs)**

In Pandas, we mainly use two methods:
1. concat() – Combine DataFrames vertically (rows) or horizontally (columns).
2. merge() – Join DataFrames using common columns or keys, similar to SQL JOINs.

## Create two DataFrames
Imagine we have employee data stored in two different DataFrames.
DataFrame 1 – Employees
import pandas as pd

df1 = pd.DataFrame({
    "Emp_ID": [101, 102, 103],
    "Name": ["Ankit", "Rahul", "Amit"]
})

df1

Emp_ID	Name
101	    Ankit
102	    Rahul
103	    Amit

## DataFrame 2 – Employee Salary
df2 = pd.DataFrame({
    "Emp_ID": [101, 102, 104],
    "Salary": [50000, 40000, 60000]
})

df2

Emp_ID	Salary
101	    50000
102	    40000
104	    60000

## Concatenate DataFrames – pd.concat()
Concatenation means combining DataFrames.

### Vertical concatenation – axis=0

df3 = pd.concat([df1, df2], axis=0)

df3
Emp_ID	Name	Salary
101	    Ankit	NaN
102	    Rahul	NaN
103	    Amit	NaN
101	    NaN	50000
102	    NaN	40000
104	    NaN	60000

Notice:

- Pandas matches columns by their names.
- Missing columns get NaN.
- It does not match records using Emp_ID.
- Duplicate indexes may appear.

Reset the index if needed:
pd.concat([df1, df2], axis=0, ignore_index=True)

### Horizontal concatenation – axis=1
pd.concat([df1, df2], axis=1)

This places DataFrames side by side, matching their index labels.

Index	Emp_ID	Name	Emp_ID	Salary
0	    101	    Ankit	101	    50000
1	    102	    Rahul	102	    40000
2	    103	    Amit	104	    60000
Important: axis=1 matches by index, not by Emp_ID. So this is not a SQL JOIN.

## Merge DataFrames – pd.merge()
Now let's move to the SQL JOIN equivalent.

We want to combine employee names and salaries using Emp_ID.

pd.merge(df1, df2, on="Emp_ID")

Output:
Emp_ID	Name	Salary
101	    Ankit	50000
102	    Rahul	40000
Only matching employee IDs are returned.

This is equivalent to an SQL INNER JOIN.

## Types of JOINs
Pandas supports the same four common JOIN types you know from SQL.

### A. Inner Join
Returns only matching records from both DataFrames.
pd.merge(df1, df2, on="Emp_ID", how="inner")

Result: Emp_ID 101 and 102.

### Left Join
Returns all records from the left DataFrame and matching records from the right DataFrame.
pd.merge(df1, df2, on="Emp_ID", how="left")

Emp_ID	Name	Salary
101	    Ankit	50000
102	    Rahul	40000
103	    Amit	NaN

### Right Join
Returns all records from the right DataFrame and matching records from the left.
pd.merge(df1, df2, on="Emp_ID", how="right")
Emp_ID	Name	Salary
101	    Ankit	50000
102	    Rahul	40000
104	    NaN	    60000

### Full Outer Join
Returns all records from both DataFrames, matching where possible.
pd.merge(df1, df2, on="Emp_ID", how="outer")

Emp_ID	Name	Salary
101	    Ankit	50000
102	    Rahul	40000
103	    Amit	NaN
104	    NaN	    60000

## Merge when column names are different
Sometimes the common key has different names.

df1 = pd.DataFrame({
    "Emp_ID": [101, 102],
    "Name": ["Ankit", "Rahul"]
})

df2 = pd.DataFrame({
    "Employee_ID": [101, 102],
    "Salary": [50000, 40000]
})

Use left_on and right_on:
pd.merge(
    df1,
    df2,
    left_on="Emp_ID",
    right_on="Employee_ID",
    how="inner"
)


- left_on → Key column from first DataFrame.
- right_on → Key column from second DataFrame.

## Handle duplicate column names using suffixes
Suppose both DataFrames have a Department column.
pd.merge(
    df1,
    df2,
    on="Emp_ID",
    suffixes=("_employee", "_salary")
)


This produces columns like:
Department_employee
Department_salary

## Important differences: concat vs merge
Feature	                concat()	        merge()
Purpose	                Combine DataFrames	Join using keys
Vertical combination	Yes	                No
Horizontal combination	Yes	                Yes
Matches common key	    No	                Yes
SQL JOIN equivalent	    No	                Yes
Main parameter	        axis	            how, on

Remember:
- concat() = Stack or place side by side.
- merge() = Match records using common keys.