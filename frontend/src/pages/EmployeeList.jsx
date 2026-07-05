import { useEffect, useState } from 'react';
import api from '../api/axios';

export default function EmployeeList() {
  const [employees, setEmployees] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    api.get('/employees')
      .then((res) => setEmployees(res.data))
      .finally(() => setLoading(false));
  }, []);

  const handleDelete = async (id) => {
    if (!confirm('Delete this employee?')) return;
    await api.delete(`/employees/${id}`);
    setEmployees((prev) => prev.filter((e) => e.id !== id));
  };

  if (loading) return <p>Loading...</p>;

  return (
    <table className="employee-table">
      <thead>
        <tr><th>Name</th><th>Email</th><th>Department</th><th>Salary</th><th></th></tr>
      </thead>
      <tbody>
        {employees.map((e) => (
          <tr key={e.id}>
            <td>{e.name}</td>
            <td>{e.email}</td>
            <td>{e.departmentName}</td>
            <td>{e.salary}</td>
            <td><button onClick={() => handleDelete(e.id)}>Delete</button></td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}