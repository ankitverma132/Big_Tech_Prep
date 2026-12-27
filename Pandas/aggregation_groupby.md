# **Aggregation & Group By**

Aggregation and GroupBy are used to analyse datasets and calculate summaries.

For example:
- Average salary of employees in each department.
- Total sales for each city.
- Maximum salary in each department.
- Number of employees in each department.
Let's understand step by step.

## Create a sample DataFrame
import pandas as pd

data = {
    "Name": ["Ankit", "Rahul", "Amit", "Priya", "Neha", "Raj"],
    "Department": ["IT", "HR", "IT", "Finance", "HR", "IT"],
    "Salary": [50000, 40000, 60000, 45000, 55000, 70000],
    "Age": [28, 25, 30, 26, 29, 32]
}

df = pd.DataFrame(data)

df

Name	Department	Salary	Age
Ankit	IT	        50000	28
Rahul	HR	        40000	25
Amit	IT	        60000	30
Priya	Finance	    45000	26
Neha	HR	        55000	29
Raj	    IT	        70000	32

## What is Aggregation?
Aggregation means calculating a summary value from multiple rows.

Pandas provides several aggregation functions.

df["Salary"].sum()       # Total salary
df["Salary"].mean()      # Average salary
df["Salary"].min()       # Minimum salary
df["Salary"].max()       # Maximum salary
df["Salary"].count()     # Number of non-missing values
df["Salary"].median()    # Middle value

df["Salary"].mean()

53333.33

df["Salary"].agg(["sum", "mean", "min", "max", "count"])


## What is GroupBy?
groupby() divides your DataFrame into groups based on a column.

For example, we have three departments:
- IT
- HR
- Finance
Let's group employees by department.
df.groupby("Department")


This creates a GroupBy object. It doesn't calculate anything until you apply an operation.
Average salary department-wise

df.groupby("Department")["Salary"].mean()

Output:
Department	Salary
Finance	    45000
HR	        47500
IT	        60000

Here is what happens:
1. Pandas groups rows by Department.
2. It collects salaries within each department.
3. It calculates the average salary for each group.

Total salary department-wise
df.groupby("Department")["Salary"].sum()


Maximum salary department-wise
df.groupby("Department")["Salary"].max()

## Multiple aggregation functions using agg()
This is particularly useful in real-world data analysis.

df.groupby("Department")["Salary"].agg(
    ["sum", "mean", "min", "max", "count"]
)

Output:
Department	sum	    mean	min	    max	    count
Finance	    45000	45000	45000	45000	1
HR	        95000	47500	40000	55000	2
IT	        180000	60000	50000	70000	3
One command gives you multiple summaries.

## GroupBy using multiple columns
You can group by more than one column.

Suppose you have Department and Age.
df.groupby(["Department", "Age"])["Salary"].mean()


Pandas first groups by Department, then by Age within each department.

This is useful when analysing more complex datasets.

## GroupBy multiple columns with different aggregations
Suppose you want:
- Average salary
- Maximum age
- Employee count
df.groupby("Department").agg({
    "Salary": "mean",
    "Age": "max",
    "Name": "count"
})


Output:
Department	Salary	Age	Name
Finance	    45000	26	1
HR	        47500	29	2
IT	        60000	32	3
Notice that we apply different aggregation functions to different columns.

## Reset index after GroupBy
By default, the grouped column becomes the index.
result = df.groupby("Department")["Salary"].mean()


If you want Department as a normal column:
result = df.groupby("Department")["Salary"].mean().reset_index()


This is useful when exporting results or doing further DataFrame operations.

## Filter groups using having-like logic
Suppose you want only departments whose average salary is greater than ₹50,000.
result = df.groupby("Department")["Salary"].mean()

result[result > 50000]


Alternatively, use filter() to retain original employee rows belonging to qualifying groups:
df.groupby("Department").filter(
    lambda x: x["Salary"].mean() > 50000
)

## Quick revision
Operation	            Code
Total	                sum()
Average	                mean()
Minimum	                min()
Maximum	                max()
Count	                count()
Multiple aggregations	agg()
Group rows	            groupby()
Convert index to column	reset_index()
Filter groups	        filter()