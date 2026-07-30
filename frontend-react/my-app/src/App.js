import logo from './logo.svg';
import './App.css';
import { Hello } from './components/hello';
import Counter from './components/count';
import Login from './components/login';
import { UseContext } from './components/UseContext';

function App() {
  return (
    <div>

      <UseContext.Provider value={"King"}>


         <Hello />

        </UseContext.Provider>


      {/* <Login/> */}
      <Counter/>
     
      
    </div>
    
  );
}

export default App;
