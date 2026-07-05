import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import ProtectedRoute from './components/ProtectedRoute';
import Login from './pages/Login';
import EmployeeList from './pages/EmployeeList';
import LeaveForm from './pages/LeaveForm';


function Dashboard() {
  return (
    <div>
      <h2>Welcome to the Dashboard</h2>
      <p><Link to="/employees">Go to Employee List</Link></p>
      <p><Link to="/leave">Apply for Leave</Link></p>
    </div>
  );
}

export default function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/dashboard" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />
          <Route path="/employees" element={<ProtectedRoute role="ADMIN"><EmployeeList /></ProtectedRoute>} />
          <Route path="/leave" element={<ProtectedRoute><LeaveForm employeeId={1} /></ProtectedRoute>} />
        </Routes>
      </BrowserRouter>
    </AuthProvider>
  );
}