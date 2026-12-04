import { useNavigate } from "react-router-dom";
function Login() {

    

    const navigate = useNavigate();
    const signIn = ()=>{

        debugger

        sessionStorage.setItem("loginToken","sometokenfromserever");
        navigate("/secure");
        
    }
    return ( <>
        <h1>Login Page</h1>
        <hr></hr>

        <button onClick={signIn}>Sign In</button>
    </> );
}

export default Login;