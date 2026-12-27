# **Handling Missing Values**

For example:
- Customer age is missing.
- Employee salary is not available.
- Joining date is empty.
- Product rating hasn't been provided.
Pandas provides methods like isna(), notna(), fillna() and dropna() to handle these situations.

## Create a DataFrame with missing values
import pandas as pd
import numpy as np

data = {
    "Name": ["Ankit", "Rahul", "Amit", "Priya"],
    "Age": [28, np.nan, 30, 26],
    "Salary": [50000, 40000, np.nan, 45000],
    "Department": ["IT", "HR", np.nan, "Finance"]
}

df = pd.DataFrame(data)

df

DataFrame
Name	Age	Salary	Department
Ankit	28	50000	IT
Rahul	NaN	40000	HR
Amit	30	NaN	NaN
Priya	26	45000	Finance



## Check missing values – isna() / isnull()
df.isna()

Returns True wherever a value is missing and False otherwise.

Count missing values in each column:
df.isna().sum()


Example output:
Name          0
Age           1
Salary        1
Department    1


Count total missing values:
df.isna().sum().sum()


Output: 3

Remember:
- isna() and isnull() do exactly the same thing.
- notna() and notnull() also do the same thing, but return the opposite result.


## Remove missing values – dropna()
### Remove rows containing at least one missing value:
df.dropna()


Only Ankit and Priya remain in this example? Actually, Priya has no missing values, so both rows remain.

### Remove columns containing missing values:

df.dropna(axis=1)

- axis=0 → Drop rows.
- axis=1 → Drop columns.
### Remove rows only when all values are missing:
df.dropna(how="all")


### Remove rows based on a specific column:
df.dropna(subset=["Age"])
This removes rows where Age is missing, without considering other columns.

Modify original DataFrame:

### Remove rows only when all values are missing:
df.dropna(how="all")


### Remove rows based on a specific column:
df.dropna(subset=["Age"])


This removes rows where Age is missing, without considering other columns.

df.dropna(subset=["Age"])

This removes rows where Age is missing, without considering other columns.

### Modify original DataFrame:

df.dropna(inplace=True)

## Fill missing values using mean, median and mode
This is especially important for ML data preparation.

Suppose Age contains:
[28, np.nan, 30, 26]

df["Age"].fillna(df["Age"].mean())

Mean = (28 + 30 + 26) / 3 = 28.

Median:
df["Age"].fillna(df["Age"].median())


Median = 28.

Mode:
df["Department"].fillna(
    df["Department"].mode()[0]
)

Mode means the most frequently occurring value.
Method	    Common use
Mean	    Numerical data without strong outliers
Median	    Numerical data with outliers or skew
Mode	    Categorical data
Fixed value	When a meaningful default exists

Important: Don't blindly replace every missing value with zero. Zero can be a real value and may distort your analysis.

## Forward fill and backward fill
These methods are particularly useful for time-series datasets.

Forward fill (ffill):

Uses the previous available value.
df["Age"] = df["Age"].ffill()


Example:
28
NaN
30


Becomes:
28
28
30


Backward fill (bfill):

Uses the next available value.
df["Age"] = df["Age"].bfill()


Example:
28
NaN
30


Becomes:
28
30
30

## Quick revision
Method	        Purpose
isna()	        Find missing values
notna()	        Find non-missing values
isna().sum()	Count missing values per column
dropna()	    Remove missing rows
dropna(axis=1)	Remove columns with missing values
fillna()	    Replace missing values
mean()	        Calculate average
median()	    Calculate middle value
mode()	        Find most frequent value
ffill()	        Fill using previous value
bfill()	        Fill using next value