# **Redux Saga**

Steps to setup Redux Saga Middleware:

Step 1: Install Required Packages 
You need redux-saga, react-redux, and typically @reduxjs/toolkit (for modern Redux setup) installed in your project. 
npm install react-redux @reduxjs/toolkit redux-saga

yarn add react-redux @reduxjs/toolkit redux-saga




Step 2: Create a Saga Middleware Instance 
In your store configuration file (e.g., src/store/index.js or src/store/store.js), import createSagaMiddleware and create an instance of it. 

import { configureStore } from '@reduxjs/toolkit';
import createSagaMiddleware from 'redux-saga';
// Import your root saga (to be created in Step 4)
import rootSaga from './sagas'; 
const sagaMiddleware = createSagaMiddleware();

Step 3: Connect the Saga Middleware to the Redux Store 
When configuring your store using Redux Toolkit's configureStore, add the sagaMiddleware to the middleware array. 

const store = configureStore({
  reducer: {
    // your reducers here (e.g., auth: authReducer)
  },
  middleware: (getDefaultMiddleware) => 
    getDefaultMiddleware().concat(sagaMiddleware),
});


Step 4: Create a Root Saga 
Create a file for your sagas (e.g., src/store/sagas.js). Define a rootSaga generator function where you will combine all individual sagas using the all effect from redux-saga/effects. 

import { all } from 'redux-saga/effects';
// Import your individual sagas (to be created later)
// import userSaga from './userSaga'; 
export default function* rootSaga() {
  yield all([
    // list your sagas here, e.g:
    // userSaga(), 
  ]);
}

Step 5: Run the Root Saga 
After creating the store, run the rootSaga using sagaMiddleware.run(). This starts the saga middleware and begins listening for actions. 

// store.js (continued)
// ... (after creating the store)
sagaMiddleware.run(rootSaga);

Step 6: Provide the Store to Your React App 
In your application's entry file (e.g., src/index.js), wrap your App component with the Provider component from react-redux and pass the configured store as a prop. 

import React from 'react';
import { createRoot } from 'react-dom/client';
import { Provider } from 'react-redux';
import App from './App';
import store from './store/store'; // path to your store file
const root = createRoot(document.getElementById('root'));
root.render(
  <Provider store={store}>
    <App />
  </Provider>
);


With these steps, Redux Saga is successfully integrated and ready to manage side effects in your application. You can now write individual sagas to handle asynchronous logic like API calls. 





------------------------------------------------------------------------------------------------------------------------------------------------------------

## Generator functions:

Generator function is like normal function but whenever it need to generate a value it does it so with the yield keyword rather than return.

Yield keyword suspends the execution & sends a value back to caller but retains enough state to enable function to resume where it left off.
It is a function that can pause and then later continue from where it left off.

When you call a generator function, instead of executing the code within it like a normal function, it will return a Generator object. Similar to how a promise can be executed by callings its then method, the code within a generator isn’t executed until you call its next method. A generator function will pause the execution of its code when it encounters a yield statement, and the result of the yield statement will be returned by that next method.

Yield operator Is used to pause & resume a generator function. Yield keyword pauses generator function & value of expression is returned to generator caller. It can be said as generator based version of return keyword.

function* generator(i) {
  yield i;
  yield i + 10;
}

const gen = generator(10);

console.log(gen.next().value);
// Expected output: 10

console.log(gen.next().value);
// Expected output: 20

O/P->
* 10
* 20


function* myGeneratorFunction(){
    console.log("Hello generator!")
    yield "Yield result one"
    console.log("Hello generator again!")
    yield "Yield result two"
    return "Generator is done"
}
const gen = myGeneratorFunction()
console.log("Calling next the first time")
const resultOne = gen.next();
console.log(resultOne);
console.log("Calling next the second time")
const resultTwo = gen.next();
console.log(resultTwo);
console.log("Calling next the third time")
const resultThree = gen.next();
console.log(resultThree);
console.log("Calling next the fourth time")
const resultFour = gen.next();
console.log(resultFour);
// Output:
// Calling next the first time
// Hello generator!
// { value: 'Yield result one', done: false }
// Calling next the second time
// Hello generator again!
// { value: 'Yield result two', done: false }
// Calling next the third time
// { value: 'Generator is done', done: true }
// Calling next the fourth time
// { value: undefined, done: true }

There are a few things to pay attention to here.
First, notice how the first line of code in myGeneratorFunction didn’t get executed until we called next on the generator; it’s important to remember that no code is executed until you make that first call.
Next, check out the result of the first next call: it’s an object containing the result of the first yield statement, along with a done property (more on the latter in a moment).
Looking at the next couple of lines, it’s clear to see that execution of myGeneratorFunction has been paused until we call next on our generator a second time.
Finally, check out what happens on the third and final time we call next on our generator. The value property of the object returned is the return value of , myGeneratorFunction and the done property is true. (If we do not define a return value for our function, value will be undefined and done will still be true).
Run this code yourself and check out what happens if you continue to call the next method after the generator is done. (Spoiler: you’ll get this object on each subsequent call: { value: undefined, done: true }, regardless of whether your function has an explicit return value)

Consider this vanilla JS generator that isn’t executed via Redux-Saga:
function getTwoPlusTwo() {
return 2 + 2
}
function* myGeneratorFunction() {
const sum = yield getTwoPlusTwo()
console.log("two plus two equals: ", sum)
}
const g = myGeneratorFunction();
console.log("calling next the first time...")
console.log("next: ", g.next())
console.log("calling next the second time...")
console.log("next: ", g.next())
// calling next the first time...
// next: { value: 4, done: false }
// calling next the second time...
// two plus two equals: undefined
// next: { value: undefined, done: true }
Check out line 20. Based on the behavior of sagas, you might expect that our sum constant would have the value of 4. After all, that’s what was returned by the function in our yield statement, and it’s the value property we get from our first call to g.next() But that’s not how yield statements work. Instead:
	• yield statements yield the value of their expression to whoever calls it
	• It is up to the caller of the next() method to provide the value that’s returned by the yield statement
Let’s look at another example to help this make sense.
function getTwoPlusTwo() {
return 2 + 2
}
function* myGeneratorFunction() {
const sum = yield getTwoPlusTwo()
console.log("two plus two equals: ", sum)
}
const g = myGeneratorFunction();
console.log("calling next the first time...")
console.log("next: ", g.next())
console.log("calling next the second time...")
console.log("next: ", g.next(5))
// calling next the first time...
// next: { value: 4, done: false }
// calling next the second time...
// two plus two equals: 5
// next: { value: undefined, done: true }
The only thing that changed here is on line 15. We passed 5 as a parameter when we called our generator’s next method. The result? That value that we passed in became the return value of our yield statement, and thus became the value of the sum constant in myGeneratorFunction .

Medium Link: https://medium.com/@tanner.west/a-few-insights-for-better-understanding-redux-saga-and-javascript-generators-68efaef44c9e

------------------------------------------------------------------------------------------------------------------------------------------------------------

## Saga Effects:

In Redux Saga, effects are plain JavaScript objects that contain instructions for the saga middleware to perform side effects such as asynchronous API calls, accessing browser storage, or dispatching actions to the Redux store.
	Common Redux Saga Effects
	Here are some of the most commonly used effects:
	• put(action): Instructs the middleware to dispatch a Redux action to the store. This is a non-blocking effect, meaning the saga continues to the next instruction immediately after yielding the put effect.
	• call(fn, ...args): Instructs the middleware to call a specified function (fn) with the provided arguments (args). It is typically used for asynchronous operations (like API calls that return a Promise) and is a blocking effect, pausing the saga until the function/Promise resolves or rejects.
	• take(pattern): Instructs the middleware to wait for a specific action (or a pattern of actions) to be dispatched to the store. The saga is suspended until a matching action is dispatched, and the result of the yield take() is the action object itself. Yield take Is a blocking call.
	• fork(fn, ...args): Instructs the middleware to perform a non-blocking call on a function or generator. The saga resumes immediately without waiting for the forked task to complete. This is useful for running multiple tasks concurrently or creating long-running background tasks.
	• select(selector, ...args): Instructs the middleware to invoke a selector function on the current Redux store state to retrieve a slice of data.
	• all([...effects]): Instructs the middleware to run multiple effects in parallel and wait for all of them to complete (similar to Promise.all()).
	• takeEvery(pattern, saga, ...args): A high-level helper that spawns a new saga task for every action dispatched that matches the pattern.
	• takeLatest(pattern, saga, ...args): A high-level helper that spawns a new saga task for every action, but automatically cancels any previously running saga task if it's still running.
	• race([...effects]): Runs multiple effects concurrently and automatically cancels the "loser" effects once one of them successfully completes (or errors). 
	

	1. Yield take
	Creates an Effect that instructs the middleware to wait for a specified action on the Store. The Generator is suspended until an action that matches pattern is dispatched.
	In Redux Saga, yield take is an Effect that instructs the middleware to pause the execution of a Saga until a specific action is dispatched to the Redux store. 
	
	take is a blocking effect, meaning the Saga will suspend its execution and wait at the yield take statement until an action matching the specified pattern is dispatched.
	In Secure src/common/redux/irxpStepUp/saga.ts:
	

	
	• Pattern Matching: 
You can specify a pattern to take to filter which actions it should capture. This pattern can be:
		• A string representing an action type (e.g., 'LOGIN').
		• An array of strings representing multiple action types (e.g., ['LOGIN', 'LOGOUT']). It will wait for any of the specified action to be dispatched.
		• A function that receives the action as an argument and returns true if the action should be matched (e.g., action => action.entities).
		• '*' or no arguments, which will match all dispatched actions.
	• Returns the Action:  type & payload
When a matching action is dispatched, yield take(pattern) will resolve with the dispatched action object, allowing the Saga to access its payload and type for further processing.
	
 It is essential for defining control flows where actions must happen in a specific order (e.g., LOGIN must be followed by LOGOUT in a login flow).
-----------------------------------------------------------------------------------------------------------------------------------------------

##  Yield takeEvery
	
	In Redux-Saga, yield takeEvery is an Effect that instructs the Redux-Saga middleware to listen for every occurrence of a specific action type and, for each occurrence, execute a corresponding Saga (generator function).
	When you use takeEvery, it means that if the specified action is dispatched multiple times in quick succession, each dispatch will trigger a new instance of the associated Saga to run at same time.
	The takeEvery effect itself is non-blocking. 
	
	In secure: src/saga/ErrorTrackingSaga.ts
	

	
	Concurrency: takeEvery does not cancel any previously started tasks. If an action is dispatched rapidly multiple times (e.g., a user clicking a button multiple times), all corresponding saga tasks will run in parallel.
	
	Non-deterministic Order: There is no guarantee that the tasks initiated by takeEvery will complete in the same order they were started, especially if they involve asynchronous operations of varying durations.
	
	Usage: It's suitable for scenarios where every single action needs to be processed, such as logging, analytics, or handling independent data fetches where the order of responses doesn't matter.
	Syntax: It typically takes two arguments: the action pattern (e.g., a string constant) to watch for and the saga (generator function) to run when that action is dispatched.
	
	yield takeEvery in Redux-Saga is non-blocking.
	-----------------------------------------------------------------------------------------------------------------------------------------------
	
##  Yield takeLatest

	In Redux Saga, the yield takeLatest effect is used to handle concurrency by ensuring that only the latest instance of a task is running at any given time.
	• Concurrency Control: 
It prevents multiple instances of the same saga from running concurrently, which is particularly useful for operations like API calls where you only care about the result of the most recent request.
	• It is non-blocking.
	• Cancellation: 
If a new action matching the pattern arrives while a previous task is active, the older task is automatically canceled, and a new one is initiated. This prevents race conditions and ensures you're always working with the most up-to-date data.
	• takeLatest effect automatically handles the cancellation of previous API calls when a new one is invoked for the same action type.
	The saga containing yield takeLatest is non-blocking and continues execution.
	
	In Secure: src/common/redux/newlyAddedPaymentId/redux/sagas/index.ts
	

	
	• In Secure src/redux/sendPatient/saga.ts:
	


	• Use Cases: takeLatest is ideal for scenarios where rapid, consecutive actions might be dispatched, but only the result of the final action matters. Common examples include:
	Search/Typeahead functionality: When a user types into a search field, multiple SEARCH_REQUEST actions might be dispatched quickly. You only want the data for the last query they typed.
	Saving user data: If a user is rapidly updating form fields, you might use takeLatest to only send the most recent version of the data to the server, preventing unnecessary intermediate API calls. 
	-----------------------------------------------------------------------------------------------------------------------------------------------
	
##  Yield takeLeading: 
	
	yield takeLeading is a Redux Saga effect creator that is used to handle a series of actions by running a saga for the first (leading) action only, and ignoring all subsequent actions of the same type until the currently running saga completes. 
	
	How it Works
	Listens for actions: It watches for a specific pattern of actions dispatched to the Redux store.
	Spawns a task: When a matching action is dispatched, it starts (spawns) a specified generator function (saga task) to handle that action.
	Blocks during execution: While the spawned saga task is running, takeLeading stops listening for further actions of that same type.
	Resumes listening: Only after the currently running saga completes its execution does takeLeading resume listening for the specified action pattern again.
	Comparison with Other Effects
	Effect 	Behavior on multiple rapid actions	Use Case
	takeEvery	Allows multiple instances to run concurrently, handling every action.	Actions that don't have side effects that conflict, like logging or simple dispatches.
	takeLatest	Cancels any running task and starts a new one with the latest action.	Handling API requests where you only care about the response to the most recent request (e.g., a type-ahead search field).
	takeLeading	Runs only the first action's task and ignores subsequent actions until the first one finishes.	Actions that should only be performed once at a time, such as processing a form submission or a login request, to prevent duplicate requests or race conditions.
	In essence, takeLeading is ideal for scenarios where you want to ensure a task runs to completion without interruption or duplication from rapid, consecutive dispatches of the same action. 
	-----------------------------------------------------------------------------------------------------------------------------------------------
	
##  Yield put
	In Redux Saga, the yield put effect is an instruction to the middleware to dispatch an action to the Redux store. 
	 yield put({ type: 'ACTION_TYPE', payload: { data: 'someValue' } });
	Key Concepts
	• Effect Creator: put is an effect creator function that, when called, returns a plain JavaScript object (an "Effect") containing instructions for the Redux Saga middleware. It does not perform the dispatch itself.
	• Middleware Responsibility: The saga middleware intercepts this yielded Effect object, interprets the instruction, and then dispatches the action to the store.
	• Non-Blocking by Default: By default, yield put(action) is a non-blocking operation. The saga dispatches the action and immediately resumes execution at the next line of code, without waiting for the action to be fully processed by the reducers or other middlewares.
	src/common/redux/irxpStepUp/saga.ts

	
	-----------------------------------------------------------------------------------------------------------------------------------------------
##  Yield call
	In Redux Saga, the yield call effect is used to call a function (including asynchronous ones like API calls) and pause the execution of the saga until that function returns a value or the operation completes. 
	yield call(fn, ...args)
	Key Concepts:
	• Blocking Effect: call is a blocking effect, meaning the generator function (saga) will be suspended until the invoked function finishes. Once complete, the saga resumes from the next line of code.
	• Promise Handling: The middleware handles the execution. If the function called returns a Promise (as is common with fetch or axios for API calls), the middleware will wait for the Promise to resolve or reject. The resolved value is then passed back into the saga at the point of the yield.
	• Error Handling: If the invoked function or Promise results in an error/rejection, the saga middleware will throw an error inside the generator, which can be caught using standard try...catch blocks within the saga. 
	• The yield call effect in Redux-Saga is primarily used to invoke functions, including synchronous ones, and pause the saga's execution until the called function returns a value. 
	Synchronous Functions: 
If the function passed to yield call is a regular, synchronous JavaScript function (one that doesn't return a Promise), the saga will pause until that function finishes executing and returns its value. The saga then resumes with the returned value.
	Asynchronous Functions: 
If the function passed to yield call is an asynchronous function (e.g., one that returns a Promise), the saga will pause until the Promise resolves or rejects. The saga then resumes with the resolved value or handles the rejection.
	In Secure src/routes/consumer/ProfileSetup/ProfileSetUpSaga.ts
	

	
	-----------------------------------------------------------------------------------------------------------------------------------------------
##  Yield all
	In Redux-Saga, yield all() is an effect combinator used to run multiple effects in parallel. It takes an array of effects (like call, put, fork, etc.) and blocks the generator function until all of those effects have resolved.
	• Parallel Execution: 
yield all() allows you to initiate multiple asynchronous operations concurrently. This is useful when you need to fetch data from different endpoints or perform various tasks that don't depend on each other's completion in a sequential manner.
	• Blocking Behavior: 
The saga will pause its execution at the yield all() statement until every effect within the array has successfully completed or one of them has rejected.
	• Error Handling: 
If any of the effects within the all() array reject, the entire all() effect will reject, and the saga will jump to the nearest error handler (e.g., a try...catch block). This behavior is similar to Promise.all().
	
	function* fetchParallelDataSaga() {
  try {
    // Both API calls run at the same time
    const [response1, response2] = yield all([
      call(fetchData1),
      call(fetchData2)
    ]);
	// This code only runs after both calls are finished
    yield put({ type: 'FETCH_PARALLEL_SUCCESS', payload: { response1, response2 } });
	} catch (error) {
    // If either call fails, the error is caught here
    yield put({ type: 'FETCH_PARALLEL_FAILURE', error });
  }
}
	
	In Secure src/redux/pricingCreateOrder/saga.ts:

	
	In Secure src/redux/fetchCart/index.ts:

	
	-----------------------------------------------------------------------------------------------------------------------------------------------
##  Yield fork
	In Redux Saga, the yield fork effect is used to start a non-blocking task (or saga) in the background, allowing the parent generator to immediately continue its own execution. 
	Key Characteristics
	• Non-blocking: Unlike yield call, yield fork does not pause the current saga until the forked task completes. The parent saga proceeds to its next instruction immediately after yielding the fork effect.
	• Concurrency: It enables running multiple sagas simultaneously or in parallel, which is useful for managing complex asynchronous flows, such as fetching data from multiple APIs at the same time.
	• Task Management: The fork effect returns a Task object, which is essentially a control descriptor for the background process. This object can be used later to manage the forked task, specifically to cancel it using the cancel effect or wait for its completion using the join effect.
	• Parent-Child Relationship: Tasks created with fork are "attached" to their parent saga. This means that if the parent saga is cancelled, all of its attached forked tasks are also automatically cancelled. Additionally, the parent saga will not terminate until all of its attached forks have completed.
	• Error Handling: Uncaught errors in a forked task will bubble up and cause the parent saga to abort. Errors cannot be caught within the parent's try...catch block because the parent continues immediately after the fork and doesn't "wait" in a blocking fashion for the child's result. 
	import { fork, takeEvery } from 'redux-saga/effects';
	
	function* fetchUsersSaga() {
	  // ... logic to fetch users
	}
	
	function* fetchProductsSaga() {
	  // ... logic to fetch products
	}
	
	function* rootSaga() {
	  yield fork(fetchUsersSaga); // Starts fetching users in the background
	  yield fork(fetchProductsSaga); // Starts fetching products in the background
	  console.log("Root saga continues execution immediately after forking");
	  // ... other logic that can run concurrently
	}
	
	• Use cases:
		• Running multiple sagas in parallel: When you need to initiate several independent background processes simultaneously (e.g., fetching data from multiple APIs).
		• Long-running background tasks: For tasks that might take a long time to complete and shouldn't block the main application flow (e.g., polling for updates, WebSocket connections).
		• Organizing sagas: In a root saga, you can fork individual domain-specific sagas to keep your codebase modular and maintainable.
		
	In Secure src/saga/rootSaga.ts

	
	function* fetchDataSaga() {
  try {
    // API call or other long-running process
    const response = yield call(apiCall); 
    yield put({ type: 'FETCH_SUCCESS', payload: response });
  } catch (error) {
    // Handle error if the task wasn't cancelled
  } finally {
    if (yield cancelled()) {
      // This block runs if the saga is cancelled
      yield put({ type: 'FETCH_CANCELLED' }); // Dispatch cleanup action
    }
  }
}
	function* watchFetchWithCancel() {
  while (true) {
    yield take('FETCH_REQUEST'); // Wait for fetch request action
    const task = yield fork(fetchDataSaga); // Start the data fetching saga in the background
	
	const action = yield take(['CANCEL_FETCH', 'FETCH_SUCCESS', 'FETCH_FAILURE']);
    if (action.type === 'CANCEL_FETCH') {
      yield cancel(task); // Cancel the running task
    }
    // If FETCH_SUCCESS or FETCH_FAILURE occurred, the loop continues and waits for the next FETCH_REQUEST
  }
}
	
	-----------------------------------------------------------------------------------------------------------------------------------------------
##  Yield Cancel
	yield cancel(task) is a non-blocking Effect in Redux-Saga that instructs the middleware to terminate a previously forked task. This is primarily used to halt ongoing background processes, such as API calls, data polling, or watchers, especially when they are no longer needed (e.g., when a user logs out or navigates away from a page). 
	Key Concepts
	• Targeting a Task: The cancel effect takes a Task object as an argument. This Task object is typically obtained as the result of a yield fork(...) effect, which runs a saga in the background.
	• Non-Blocking: Similar to yield fork, yield cancel(task) is non-blocking. The saga that yields the cancel effect will resume immediately after initiating the cancellation, without waiting for the cancelled task to fully stop.
	• Downward Propagation: Cancellation propagates downward through the task hierarchy. If a parent task is cancelled, all of its child tasks (forked within the parent) are also cancelled.
	• yield cancelled(): Inside the finally block, you can use the yield cancelled() effect to check if the saga was terminated by a cancellation signal.
	yield cancel(task) can indeed be used to cancel an ongoing API call, provided that the API call is part of a Saga task that is currently running.
	function* backgroundSync() {
	  try {
	    while (true) {
	      // Perform background synchronization logic
	      yield call(someApiCall); // This could be a long-running operation
	      yield delay(5000); // Wait for 5 seconds before next sync
	    }
	  } finally {
	    // This block will execute if the task is cancelled
	    if (yield cancelled()) {
	      console.log('Background sync task cancelled, performing cleanup...');
	      // Dispatch an action to indicate cancellation or perform other cleanup
	    }
	  }
	}
	
	function* watchBackgroundSync() {
	  while (true) {
	    yield take('START_BACKGROUND_SYNC');
	    const bgSyncTask = yield fork(backgroundSync); // Fork the background sync task
	
	    yield take('STOP_BACKGROUND_SYNC');
	    yield cancel(bgSyncTask); // Cancel the background sync task
	  }
	}
	--------------------------------------------
	function* fetchDataSaga() {
  try {
    // API call or other long-running process
    const response = yield call(apiCall); 
    yield put({ type: 'FETCH_SUCCESS', payload: response });
  } catch (error) {
    // Handle error if the task wasn't cancelled
  } finally {
    if (yield cancelled()) {
      // This block runs if the saga is cancelled
      yield put({ type: 'FETCH_CANCELLED' }); // Dispatch cleanup action
    }
  }
}
	function* watchFetchWithCancel() {
  while (true) {
    yield take('FETCH_REQUEST'); // Wait for fetch request action
    const task = yield fork(fetchDataSaga); // Start the data fetching saga in the background
	
	const action = yield take(['CANCEL_FETCH', 'FETCH_SUCCESS', 'FETCH_FAILURE']);
    if (action.type === 'CANCEL_FETCH') {
      yield cancel(task); // Cancel the running task
    }
    // If FETCH_SUCCESS or FETCH_FAILURE occurred, the loop continues and waits for the next FETCH_REQUEST
  }
}
	
	When to use yield cancel(task):
	• Manual Control: When you need explicit control over when a background task should stop, such as a user clicking a "Stop Sync" button.
	• Resource Management: To free up resources held by a long-running task that is no longer needed.
	• Preventing Stale Data: To stop a data-fetching task if the user navigates away from a component before the data is received.
	
-----------------------------------------------------------------------------------------------------------------------------------------------
##  Yield Join
	In Redux-Saga, yield join(task) is an effect used to block the execution of the current saga until a previously forked task completes.
	Key Concepts
	• yield fork(): This effect is used to start a new saga (or a function that returns a Promise) in the background, without pausing the current saga. It returns a Task object, and the parent saga immediately continues its execution.
	• yield join(task): This effect takes the Task object returned by a yield fork as an argument. When a saga yields join(task), it pauses its own execution and waits for that specific task to terminate. Once the joined task finishes, the saga resumes. 
	Purpose and Behavior
	• Synchronization:  join is primarily used to synchronize the execution of a parent saga with one or more non-blocking child tasks (created with fork). It allows the parent to wait for the results of background operations before proceeding with subsequent logic.
	• Result Propagation: The yield join(task) will resolve to the same outcome as the joined task:
	• If the task finishes successfully, join returns the result value.
	• If the task encounters an error, the join effect will throw an error in the parent saga, which can be caught using a try/catch block.
	• If the task is cancelled, the cancellation propagates to the saga executing the join effect.
	• Blocking vs. Non-blocking: fork is non-blocking, while join is a blocking effect. The combination of fork and join allows for managing parallel, asynchronous flows with precise control over when the results are needed. 
	import { fork, join, put, call } from 'redux-saga/effects';
import Api from './path/to/api';
	function* fetchUsersSaga() {
  const users = yield call(Api.fetch, '/users');
  // ... process users
  return users; // return value
}
	function* mainSaga() {
  // Start the task in the background (non-blocking)
  const task = yield fork(fetchUsersSaga); 
  
  // The mainSaga can do other things here if needed
  yield put({ type: 'SHOW_LOADING_INDICATOR' });
	// Wait for the 'fetchUsersSaga' task to complete (blocking)
  try {
    const usersResult = yield join(task); 
    yield put({ type: 'FETCH_USERS_SUCCESS', payload: usersResult });
  } catch (error) {
    yield put({ type: 'FETCH_USERS_FAILURE', payload: error });
  }
}
	
-----------------------------------------------------------------------------------------------------------------------------------------------
##  yield race
	In Redux Saga, the yield race effect is used to run multiple effects (tasks) in parallel, but it only waits for and returns the result of the first one that resolves or rejects. Crucially, the "loser" effects that are still running are automatically cancelled. 
	The race effect is similar in concept to Promise.race() but operates on Redux Saga effects within a generator function. 

		
		
	How it Works
	When you yield race({...}), you pass an object where each property value is a different effect (e.g., call, take, delay). The Saga middleware starts all these effects concurrently. The saga then pauses until one of them completes. 
	The result of the yield race is an object that has only one property: the key corresponding to the effect that finished first. The value of that property is the result of the winning effect, while all other potential properties are undefined. 
	Key Features
	• Concurrency: It allows you to manage multiple potential outcomes for a single scenario.
	• Automatic Cancellation: The most important feature is that any ongoing "loser" effects are automatically cancelled, preventing memory leaks or unintended side effects from unfinished tasks.
	• Result Structure: The result object clearly indicates which effect won the race. 
	Common Use Case: Timeout Handling
	A very common use case is to constrain an asynchronous request with a timeout. 
	
	import { race, call, put, delay } from 'redux-saga/effects'
	function* fetchPostsWithTimeout() {
  const { posts, timeout } = yield race({
    posts: call(fetchApi, '/posts'), // Effect 1: API call
    timeout: delay(1000)             // Effect 2: a 1-second delay
  })
	if (posts) {
    yield put({ type: 'POSTS_RECEIVED', posts }) // API call won
  } else if (timeout) {
    yield put({ type: 'TIMEOUT_ERROR' })         // Delay won, so the API timed out
  }
}
	In this example, if the API call finishes within 1 second, the posts object will be populated, and the timeout property will be undefined. If 1 second passes before the API returns, the timeout property gets a value, the posts API call is automatically cancelled, and a TIMEOUT_ERROR action is dispatched.