
import { useContext } from "react";
import { UseContext } from "./UseContext";

export const Hi=()=>{

const myname=useContext(UseContext)

    return(
        <div>
            <h1>Hiiii yehhh......{myname}</h1>


        </div>
    )
}