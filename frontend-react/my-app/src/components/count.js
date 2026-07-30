import { useReducer } from "react";

const initialState = 0;

function reducer(state, action) {
  switch (action.type) {
    case "increment":
      return state + 1;

    case "decrement":
      return state > 0 ? state - 1 : 0;

    case "reset":
      return 0;

    default:
      return state;
  }
}

function Counter() {
  const [count, dispatch] = useReducer(reducer, initialState);

  return (
    <div className="container mt-5 text-center">
      <h2>Counter: {count}</h2>

      <button
        className="btn btn-success me-2"
        onClick={() => dispatch({ type: "increment" })}
      >
        +
      </button>

      <button
        className="btn btn-danger me-2"
        onClick={() => dispatch({ type: "decrement" })}
      >
        -
      </button>

      <button
        className="btn btn-warning"
        onClick={() => dispatch({ type: "reset" })}
      >
        Reset
      </button>
    </div>
  );
}

export default Counter;