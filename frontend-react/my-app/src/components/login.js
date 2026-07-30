// import { useState } from "react";
// import { useEffect } from "react";

// function Login() {
//   const [username, setUsername] = useState("");
//   const [password, setPassword] = useState("");

//   const handleLogin = (e) => {
//     e.preventDefault();

//     alert(`Username: ${username}\nPassword: ${password}`);
//   };



//   useEffect(() => {
//     // This effect will run when the component mounts and when the username or password changes
//     console.log("Component Renedered");
//   });




//   return (
//     <div className="container mt-5">
//       <div className="row justify-content-center">
//         <div className="col-md-5">
//           <div className="card shadow">
//             <div className="card-header bg-primary text-white text-center">
//               <h3>Login Form</h3>
//             </div>

//             <div className="card-body">
//               <form onSubmit={handleLogin}>

//                 <div className="mb-3">
//                   <label htmlFor="username" className="form-label">
//                     Username
//                   </label>
//                   <input
//                     type="text"
//                     id="username"
//                     className="form-control"
//                     placeholder="Enter Username"
//                     value={username}
//                     onChange={(e) => setUsername(e.target.value)}
//                     required
//                   />
//                 </div>

//                 <div className="mb-3">
//                   <label htmlFor="password" className="form-label">
//                     Password
//                   </label>
//                   <input
//                     type="password"
//                     id="password"
//                     className="form-control"
//                     placeholder="Enter Password"
//                     value={password}
//                     onChange={(e) => setPassword(e.target.value)}
//                     required
//                   />
//                 </div>

//                 <div className="d-grid">
//                   <button type="submit" className="btn btn-primary">
//                     Login
//                   </button>
//                 </div>

//               </form>
//             </div>

            
//           </div>
//         </div>
//       </div>
//     </div>
//   );
// }

// export default Login;

import { useRef } from "react";

function Login() {
  const usernameRef = useRef(null);
  const passwordRef = useRef(null);

  const handleLogin = (e) => {
    e.preventDefault();

    alert(
      `Username: ${usernameRef.current.value}\nPassword: ${passwordRef.current.value}`
    );
  };

  return (
    <div className="container mt-5">
      <div className="row justify-content-center">
        <div className="col-md-5">
          <div className="card shadow">
            <div className="card-header bg-primary text-white text-center">
              <h3>Login Form</h3>
            </div>

            <div className="card-body">
              <form onSubmit={handleLogin}>

                <div className="mb-3">
                  <label htmlFor="username" className="form-label">
                    Username
                  </label>
                  <input
                    type="text"
                    id="username"
                    className="form-control"
                    placeholder="Enter Username"
                    ref={usernameRef}
                    required
                  />
                </div>

                <div className="mb-3">
                  <label htmlFor="password" className="form-label">
                    Password
                  </label>
                  <input
                    type="password"
                    id="password"
                    className="form-control"
                    placeholder="Enter Password"
                    ref={passwordRef}
                    required
                  />
                </div>

                <div className="d-grid">
                  <button type="submit" className="btn btn-primary">
                    Login
                  </button>
                </div>

              </form>
            </div>

            
          </div>
        </div>
      </div>
    </div>
  );
}

export default Login;