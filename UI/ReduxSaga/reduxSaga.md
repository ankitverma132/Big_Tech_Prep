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

`take(pattern)` pauses a generator saga until a matching Redux action is dispatched, then resumes and gives you that action object.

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

### Waiting for a Login Action

```js
import { take, call, put } from 'redux-saga/effects';

function* loginFlow() {
  while (true) {
    // Pause until a LOGIN_REQUEST action is dispatched.
    const action = yield take('LOGIN_REQUEST');

    try {
      const user = yield call(apiLogin, action.payload);
      yield put({ type: 'LOGIN_SUCCESS', payload: user });
    } catch (error) {
      yield put({ type: 'LOGIN_FAILURE', error: error.message });
    }
  }
}
```

### Waiting for Success or Failure

```js
import { take, put, call } from 'redux-saga/effects';

function* watchAuthFlow() {
  while (true) {
    // Wait for a login request.
    const { payload } = yield take('LOGIN_REQUEST');

    // Start login API call (non-blocking or handled elsewhere)
    // ...

    // Pause until success or failure is dispatched.
    const action = yield take(['LOGIN_SUCCESS', 'LOGIN_FAILURE']);

    if (action.type === 'LOGIN_SUCCESS') {
      yield put({ type: 'REDIRECT_TO_DASHBOARD' });
    } else {
      yield put({ type: 'SHOW_ERROR_TOAST', error: action.error });
    }
  }
}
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

```js
import { call, put, takeEvery } from 'redux-saga/effects';

// 1. Mock API call
const fetchUserApi = (userId) =>
  fetch(`https://typicode.com{userId}`).then((res) =>
    res.json()
  );

// 2. Worker Saga: runs every time 'USER_FETCH_REQUESTED' is dispatched
function* fetchUser(action) {
  try {
    // Pause and wait for the API promise to resolve
    const user = yield call(fetchUserApi, action.payload.userId);

    // Dispatch a success action with the fetched data
    yield put({ type: 'USER_FETCH_SUCCEEDED', payload: user });
  } catch (error) {
    // Dispatch a failure action if the API call throws an error
    yield put({ type: 'USER_FETCH_FAILED', payload: error.message });
  }
}

// 3. Watcher Saga: listens for the action and spawns a new fetchUser task
export function* watchFetchUser() {
  yield takeEvery('USER_FETCH_REQUESTED', fetchUser);
}
```

### Register the Watcher in the Root Saga

```js
// rootSaga.js
import { all, fork } from 'redux-saga/effects';
import { watchFetchUser } from './userSaga';

export default function* rootSaga() {
  yield all([fork(watchFetchUser)]);
}
```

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

```js
import { call, put, takeLatest } from 'redux-saga/effects';

// Mock API call
const fetchUserApi = (userId) =>
  fetch(`https://typicode.com{userId}`).then(res => res.json());

// 1. Worker Saga: Executes the async task
function* fetchUserWorker(action) {
  try {
    // Pause and wait for the API promise to resolve
    const user = yield call(fetchUserApi, action.payload.userId);

    // Dispatch a success action with the retrieved data
    yield put({ type: 'USER_FETCH_SUCCEEDED', payload: user });
  } catch (error) {
    // Dispatch a failure action if the request fails
    yield put({ type: 'USER_FETCH_FAILED', payload: error.message });
  }
}

// 2. Watcher Saga: Listens for dispatched actions
function* watchFetchUser() {
  // Cancels any pending fetchUserWorker if a new USER_FETCH_REQUESTED is dispatched
  yield takeLatest('USER_FETCH_REQUESTED', fetchUserWorker);
}

export default watchFetchUser;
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

```js
import { takeLeading, call, put } from 'redux-saga/effects';

// 1. Worker Saga: performs the async task
function* submitOrderSaga(action) {
  try {
    const response = yield call(api.submitOrder, action.payload);
    yield put({ type: 'SUBMIT_ORDER_SUCCESS', payload: response });
  } catch (error) {
    yield put({ type: 'SUBMIT_ORDER_FAILURE', error: error.message });
  }
}

// 2. Watcher Saga: uses takeLeading to ignore extra clicks while running
export function* watchOrderSubmission() {
  yield takeLeading('SUBMIT_ORDER_REQUEST', submitOrderSaga);
}
```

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

```js
import { call, put, takeLatest } from 'redux-saga/effects';

// 1. Worker Saga: handles the async task and dispatches results
function* fetchUserSaga(action) {
  try {
    // Call an API (pauses until the promise resolves)
    const user = yield call(fetch, `/api/users/${action.payload.userId}`);
    const data = yield user.json();

    // Dispatch a success action to the Redux store
    yield put({ type: 'USER_FETCH_SUCCEEDED', payload: data });
  } catch (error) {
    // Dispatch a failure action if an error occurs
    yield put({ type: 'USER_FETCH_FAILED', message: error.message });
  }
}

// 2. Watcher Saga: listens for the trigger action
function* mySaga() {
  yield takeLatest('USER_FETCH_REQUESTED', fetchUserSaga);
}

export default mySaga;
```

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
import { call, put, takeEvery } from 'redux-saga/effects';

// 1. A standard async function (e.g., fetching data from an API)
const fetchUserApi = (userId) => {
  return fetch(`https://typicode.com{userId}`)
    .then((response) => response.json());
};

// 2. Worker Saga: pauses at `yield call` until the Promise resolves
function* fetchUserWorker(action) {
  try {
    // Syntax: yield call(fn, ...args)
    const user = yield call(fetchUserApi, action.payload.userId);

    // Dispatch a success action with the returned data
    yield put({ type: 'USER_FETCH_SUCCEEDED', user });
  } catch (error) {
    // Dispatch a failure action if the API call rejects
    yield put({ type: 'USER_FETCH_FAILED', message: error.message });
  }
}

// 3. Watcher Saga: listens for actions and triggers the worker
function* watchFetchUser() {
  yield takeEvery('USER_FETCH_REQUESTED', fetchUserWorker);
}
```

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

If any effect inside `yield all([...])` fails, `all` throws at that `yield`; sibling saga effects are cancelled.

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

```js
import { fork, call, put, takeLatest } from 'redux-saga/effects';

// Worker sagas that run in the background
function* fetchUsers() {
  const users = yield call(fetch, '/api/users').then(res => res.json());
  yield put({ type: 'FETCH_USERS_SUCCESS', payload: users });
}

function* fetchPosts() {
  const posts = yield call(fetch, '/api/posts').then(res => res.json());
  yield put({ type: 'FETCH_POSTS_SUCCESS', payload: posts });
}

// Main saga using yield fork
function* loadDashboardSaga() {
  // Both tasks start immediately without waiting for the other to finish
  const usersTask = yield fork(fetchUsers);
  const postsTask = yield fork(fetchPosts);

  // This logs immediately, before the API calls resolve
  console.log('Dashboard requests started in the background!');
}

export function* watchDashboard() {
  yield takeLatest('LOAD_DASHBOARD', loadDashboardSaga);
}
```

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

### Example: Start and Cancel a Background Task

```js
import { take, put, call, fork, cancel, cancelled, delay } from 'redux-saga/effects';

// Background worker task
function* backgroundSync() {
  try {
    while (true) {
      const data = yield call(fetchApiData);
      yield put({ type: 'SYNC_SUCCESS', payload: data });
      yield delay(5000); // Wait 5 seconds before next sync
    }
  } finally {
    // Check if the task was explicitly cancelled
    if (yield cancelled()) {
      yield put({ type: 'SYNC_CANCELLED' });
    }
  }
}

// Watcher saga
export function* watchSync() {
  while (yield take('START_SYNC')) {
    // 1. Start the task in the background
    const syncTask = yield fork(backgroundSync);

    // 2. Wait for the user to dispatch a stop action
    yield take('STOP_SYNC');

    // 3. Cancel the background task
    yield cancel(syncTask);
  }
}
```

Sequence:

1. `yield fork(backgroundSync)` starts `backgroundSync` in the background and returns its task handle as `syncTask`. The watcher continues.
2. `yield take('STOP_SYNC')` pauses the watcher until that action arrives.
3. When it arrives, the watcher resumes and runs `yield cancel(syncTask)`.
4. Saga cancels `backgroundSync`, which runs its `finally` block.
5. `yield cancelled()` returns `true`, so `SYNC_CANCELLED` is dispatched.

### Register the Watcher in the Root Saga

```js
import { all, fork } from 'redux-saga/effects';
import { watchSync } from './watchSync';

export default function* rootSaga() {
  yield all([fork(watchSync)]);
}
```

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
