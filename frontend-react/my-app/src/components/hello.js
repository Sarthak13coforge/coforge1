
import React from 'react';  
import { Hi } from './hi';
export function Hello(){

    // use State hook

    const [name, setName] = React.useState("King");


    const changeName = () => {
        setName("God")
    }


    return (
        <div>
            <h1>hello world function</h1>
            {/* <h1>name from parent app.js is  {props.myname}</h1>
            <h1>name from useState hook is  {name}</h1>
            {/* <button onClick={changeName}>change name</button> */}
            {/* <button onClick={() => setName("God")}>change name</button>  */}

            <Hi />
        </div>
    )
}



// import React, { Component } from 'react';

// export class Hello extends Component{

//     name = "King"
//     render(){
//         return (
//             <div>
//                 <h1>hello world class {this.name}</h1>
//                 <h1>name from parent app.js is  {this.props.myname}</h1>
//             </div>
//         )
//     }
// }