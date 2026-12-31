# Redux Saga

Redux Saga is a middleware for managing application side effects in Redux, such as API calls, browser storage access, and action dispatches.

## Table of Contents

- [Installation and Store Setup](#installation-and-store-setup)
- [JavaScript Generator Functions](#javascript-generator-functions)
- [Saga Effects](#saga-effects)
- [take](#take)
- [takeEvery](#takeevery)
- [takeLatest](#takelatest)
- [takeLeading](#takeleading)
- [put](#put)
- [call](#call)
- [all](#all)
- [fork](#fork)
- [cancel](#cancel)
- [join](#join)
- [race](#race)

---

## Installation and Store Setup

### 1. Install the required packages

```bash
npm install react-redux @reduxjs/toolkit redux-saga
```

Or use Yarn:

```bash
yarn add react-redux @reduxjs/toolkit redux-saga
```

### 2. Create the saga middleware

Create the middleware in the store configuration file:

```js
// src/store/store.js
import { configureStore } from '@reduxjs/toolkit';
import createSagaMiddleware from 'redux-saga';
import rootSaga from './sagas';

const sagaMiddleware = createSagaMiddleware();
```

### 3. Connect the middleware to the Redux store

```js
const store = configureStore({
  reducer: {
    // auth: authReducer,
  },
  middleware: (getDefaultMiddleware) =>
    getDefaultMiddleware().concat(sagaMiddleware),
});
```

### 4. Create a root saga

```js
// src/store/sagas.js
import { all } from 'redux-saga/effects';

// Import individual sagas here.
// import userSaga from './userSaga';

export default function* rootSaga() {
  yield all([
    // userSaga(),
  ]);
}
```

### 5. Run the root saga

Run it after creating the store:

```js
sagaMiddleware.run(rootSaga);
```

### 6. Provide the store to React

```jsx
import React from 'react';
import { createRoot } from 'react-dom/client';
import { Provider } from 'react-redux';
import App from './App';
import store from './store/store';

const root = createRoot(document.getElementById('root'));

root.render(
  <Provider store={store}>
    <App />
  </Provider>,
);
```

Redux Saga is now ready to manage asynchronous operations and other side effects.

---

## JavaScript Generator Functions

A generator function is a special function that can pause execution and resume later. It uses `yield` instead of immediately returning one value.

```js
function* generator() {
  yield 10;
  yield 20;
}

const gen = generator();

console.log(gen.next().value); // 10
console.log(gen.next().value); // 20
```

Generator functions:

- Return a generator object when called.
- Do not execute their body until `next()` is called.
- Pause at each `yield`.
- Resume from the point where they paused on the next call to `next()`.
- Return an object containing `value` and `done`.

### Example

```js
function* myGeneratorFunction() {
  console.log('Hello generator!');
  yield 'Yield result one';

  console.log('Hello generator again!');
  yield 'Yield result two';

  return 'Generator is done';
}

const gen = myGeneratorFunction();

console.log(gen.next());
console.log(gen.next());
console.log(gen.next());
console.log(gen.next());
```

Output:

```text
{ value: 'Yield result one', done: false }
Hello generator again!
{ value: 'Yield result two', done: false }
Generator is done
{ value: 'Generator is done', done: true }
{ value: undefined, done: true }
```

Your generator does not execute until `next()` is called for the first time.

### Passing Values into `yield`

In a plain JavaScript generator, `next(value)` provides the value returned by the current `yield` expression.

```js
function getTwoPlusTwo() {
  return 2 + 2;
}

function* myGeneratorFunction() {
  const sum = yield getTwoPlusTwo();
  console.log('two plus two equals:', sum);
}

const gen = myGeneratorFunction();

console.log(gen.next()); // { value: 4, done: false }
console.log(gen.next()); // two plus two equals: undefined
console.log(gen.next(5)); // two plus two equals: 5
```

Key behavior:

- `yield` sends an expression's value to the caller.
- The caller can send a value back using `generator.next(value)`.
- The sent value becomes the result of the `yield` expression.

Reference: [A Few Insights for Better Understanding Redux Saga and JavaScript Generators](https://medium.com/@tanner.west/a-few-insights-for-better-understanding-redux-saga-and-javascript-generators-68efaef44c9e)

---

## Saga Effects

Effects are plain JavaScript objects that tell the Redux Saga middleware what operation to perform.

| Effect | Behavior |
| --- | --- |
| `put(action)` | Dispatch a Redux action. |
| `call(fn, ...args)` | Call a function and block until it completes. |
| `take(pattern)` | Wait for a matching action. |
| `fork(fn, ...args)` | Start a non-blocking background task. |
| `select(selector, ...args)` | Read and return a value from Redux state. |
| `all([...effects])` | Run effects in parallel and wait for all. |
| `takeEvery(pattern, saga, ...args)` | Start a new saga for every matching action. |
| `takeLatest(pattern, saga, ...args)` | Cancel the previous task and run the latest one. |
| `takeLeading(pattern, saga, ...args)` | Run only the first task and ignore matches until it finishes. |
| `race({...effects})` | Run effects concurrently and cancel the remaining effects when one wins. |

---

## `take`

`take(pattern)` waits for a matching action and suspends the saga until that action is dispatched.

```js
const action = yield take('LOGIN');
```

It is a blocking effect. The generator resumes with the dispatched action object.

Supported patterns include:

- A string action type: `'LOGIN'`
- An array of action types: `['LOGIN', 'LOGOUT']`
- A function: `(action) => action.payload?.isValid`
- `'*'` or no arguments: matches all actions

The result contains the action's `type` and `payload`.

```js
const action = yield take('LOGIN');

console.log(action.type); // LOGIN
console.log(action.payload);
```

`take` is useful when actions must occur in a specific order, such as waiting for `LOGIN` and then `LOGOUT`.

---

## `takeEvery`

`takeEvery(pattern, saga, ...args)` starts a new saga task whenever a matching action is dispatched.

```js
import { takeEvery } from 'redux-saga/effects';

yield takeEvery('FETCH_USER', fetchUser);
```

Key characteristics:

- Non-blocking.
- Does not cancel previously started tasks.
- Rapid actions can start multiple tasks concurrently.
- Tasks may finish in a nondeterministic order.
- Suitable for logging, analytics, and independent data fetches.

---

## `takeLatest`

`takeLatest(pattern, saga, ...args)` cancels the previously running task and starts a new task for the latest matching action.

```js
import { takeLatest } from 'redux-saga/effects';

yield takeLatest('SEARCH_REQUEST', search);
```

Key characteristics:

- Non-blocking.
- Cancels an older task when a new matching action arrives.
- Prevents stale API responses from overwriting newer data.
- Suitable for search and typeahead, form autosave, and filtering.

```js
function* search(action) {
  try {
    const response = yield call(searchApi, action.payload);
    yield put({ type: 'SEARCH_SUCCESS', payload: response });
  } catch (error) {
    yield put({ type: 'SEARCH_FAILURE', payload: error });
  }
}
```

---

## `takeLeading`

`takeLeading(pattern, saga, ...args)` runs a saga for the first matching action and ignores subsequent matching actions until the first task completes.

```js
import { takeLeading } from 'redux-saga/effects';

yield takeLeading('SUBMIT_FORM', submitForm);
```

It is useful for form submissions and login requests where duplicate requests must be prevented.

| Effect | Behavior for rapid repeated actions |
| --- | --- |
| `takeEvery` | Runs every task concurrently. |
| `takeLatest` | Cancels the previous task and runs the latest one. |
| `takeLeading` | Runs the first task and ignores later actions until it finishes. |

---

## `put`

`put(action)` dispatches an action to the Redux store.

```js
yield put({
  type: 'ACTION_TYPE',
  payload: { data: 'someValue' },
});
```

Key characteristics:

- It returns an effect object.
- Redux Saga middleware performs the dispatch.
- It is non-blocking.
- The saga resumes immediately after dispatching the action.

---

## `call`

`call(fn, ...args)` invokes a function and suspends the saga until the function completes.

```js
const response = yield call(fetch, '/api/users');
```

Key characteristics:

- Blocking for both synchronous and asynchronous functions.
- Handles Promise resolution and rejection.
- Makes API calls and other functions easier to test.
- A resolved Promise value is returned to the saga.
- A Promise rejection or thrown error is raised inside the generator and can be handled with `try/catch`.

```js
function* fetchUsers() {
  try {
    const users = yield call(apiFetchUsers);
    yield put({ type: 'FETCH_USERS_SUCCESS', payload: users });
  } catch (error) {
    yield put({ type: 'FETCH_USERS_FAILURE', payload: error });
  }
}
```

---

## `all`

`all([...effects])` runs multiple effects in parallel and waits for all of them to complete.

```js
import { all, call, put } from 'redux-saga/effects';

function* fetchParallelDataSaga() {
  try {
    const [response1, response2] = yield all([
      call(fetchData1),
      call(fetchData2),
    ]);

    yield put({
      type: 'FETCH_PARALLEL_SUCCESS',
      payload: { response1, response2 },
    });
  } catch (error) {
    yield put({
      type: 'FETCH_PARALLEL_FAILURE',
      payload: error,
    });
  }
}
```

`all` is similar to `Promise.all()`:

- Effects start concurrently.
- Execution waits until all effects complete.
- If one effect rejects or throws, the `all` effect rejects.

---

## `fork`

`fork(fn, ...args)` starts a non-blocking background task.

```js
import { fork } from 'redux-saga/effects';

function* rootSaga() {
  yield fork(fetchUsersSaga);
  yield fork(fetchProductsSaga);

  console.log('Root saga continues immediately');
}
```

Key characteristics:

- Unlike `call`, `fork` does not wait for the task to complete.
- The parent saga continues immediately.
- `fork` returns a task object.
- Forked tasks are children of the parent task.
- Cancelling a parent cancels its attached child tasks.
- An uncaught error in a forked task can abort the parent saga.

Use cases:

- Running independent sagas in parallel.
- Polling or WebSocket connections.
- Managing long-running background tasks.

---

## `cancel`

`cancel(task)` cancels a previously forked task.

```js
const task = yield fork(backgroundSync);

yield take('STOP_BACKGROUND_SYNC');
yield cancel(task);
```

Key characteristics:

- Takes the task object returned by `fork`.
- Is non-blocking.
- Cancellation propagates from a parent task to its child tasks.
- A cancelled saga runs its `finally` block.
- Use `cancelled()` to determine whether cancellation caused the `finally` block.

```js
function* backgroundSync() {
  try {
    while (true) {
      yield call(someApiCall);
      yield delay(5000);
    }
  } finally {
    if (yield cancelled()) {
      console.log('Background sync cancelled');
    }
  }
}
```

Use cancellation for:

- Stopping polling or background synchronization.
- Freeing resources after navigation or logout.
- Preventing stale data from being processed.

---

## `join`

`join(task)` blocks the current saga until a previously forked task completes.

```js
import { fork, join, put } from 'redux-saga/effects';

function* fetchUsersSaga() {
  const users = yield call(apiFetchUsers);
  return users;
}

function* mainSaga() {
  const task = yield fork(fetchUsersSaga);

  yield put({ type: 'SHOW_LOADING_INDICATOR' });

  try {
    const users = yield join(task);
    yield put({ type: 'FETCH_USERS_SUCCESS', payload: users });
  } catch (error) {
    yield put({ type: 'FETCH_USERS_FAILURE', payload: error });
  }
}
```

Key characteristics:

- `fork` starts work without blocking.
- `join` waits for a specific forked task.
- Successful tasks return their result.
- Errors thrown by the task propagate to the parent and can be caught.
- Cancelling a joined task can propagate cancellation to the parent saga.

---

## `race`

`race({...effects})` runs multiple effects concurrently and returns the result of the first completed effect.

```js
import { call, delay, put, race } from 'redux-saga/effects';

function* fetchPostsWithTimeout() {
  const { posts, timeout } = yield race({
    posts: call(fetchApi, '/posts'),
    timeout: delay(1000),
  });

  if (posts) {
    yield put({ type: 'POSTS_RECEIVED', payload: posts });
  } else if (timeout) {
    yield put({ type: 'TIMEOUT_ERROR' });
  }
}
```

Key characteristics:

- The winner is identified by the object key that receives a value.
- Losing effects are automatically cancelled.
- It is commonly used for timeouts, user cancellation, and competing operations.
