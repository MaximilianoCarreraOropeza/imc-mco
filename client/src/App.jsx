import { useState } from 'react'
import IMCController from './controller/imc.controller'

function App() {
  const [IMC, setIMC] = useState({peso: 0,altura: 0})
  const [result, setResult] = useState(null)

  const handleSubmit = async (e) => {
    e.preventDefault()
    const data = await IMCController.calculateIMC(IMC)
    if(data && data.data !== undefined){
      console.log(data.data)
      setResult(data.data)
    }
  }

  return (
    <>
      <nav className="navbar navbar-dark bg-dark mb-4">
        <div className="container-fluid">
          <span className="navbar-brand mb-0 h1">
            Maximiliano Carrera Oropeza - 10 C
          </span>
        </div>
      </nav> 

      <div className="container">
        <div className="card" style={{ maxWidth: '500px', margin: '0 auto' }}>
          <div className="card-body">
            <form onSubmit={handleSubmit}>
              <div className="mb-3">
                <label className="form-label">Peso</label>
                <input 
                  type="number" 
                  className="form-control"
                  value={IMC.peso}
                  onChange={(e) => setIMC({...IMC, peso: e.target.value})}
                  required
                />
              </div>
              <div className="mb-3">
                <label className="form-label">Altura</label>
                <input 
                  type="number" 
                  className="form-control"
                  value={IMC.altura}
                  onChange={(e) => setIMC({...IMC, altura: e.target.value})}
                  required
                />
              </div>
              <button type="submit" className="btn btn-primary">Calcular IMC</button>
            </form>  
            {result !== null && (
              <div div className="alert alert-success mt-3 text-center">
                <h4>Resultado: {result.toFixed(2)}</h4>
              </div>
            )}
          </div>
        </div>
      </div>
    </>
  )
}

export default App
