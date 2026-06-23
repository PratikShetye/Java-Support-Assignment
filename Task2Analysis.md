Q1. What is the exact cause of ConcurrentModificationException in Java?

ConcurrentModificationException occurs when a collection is modified while it is being iterated.

Q2. What code pattern at line 142 most likely triggered this error?

for(Transaction t : transactions){
    transactions.remove(t);
}

Q3. Provide the minimal code change that resolves this safely.

Iterator<Transaction> iterator = transactions.iterator();

while(iterator.hasNext()){

    Transaction t = iterator.next();

    if(condition){
        iterator.remove();
    }
}