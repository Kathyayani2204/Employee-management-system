import { useState } from 'react';
import api from '../api/axios';

export default function LeaveForm({ employeeId }) {
  const [startDate, setStartDate] = useState('');
  const [endDate, setEndDate] = useState('');
  const [reason, setReason] = useState('');
  const [message, setMessage] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (new Date(endDate) < new Date(startDate)) {
      setMessage('End date must be after start date');
      return;
    }
    try {
      await api.post(`/leave-requests/${employeeId}`, { startDate, endDate, reason });
      setMessage('Leave request submitted!');
      setStartDate(''); setEndDate(''); setReason('');
    } catch (err) {
      setMessage(err.response?.data?.error || 'Submission failed');
    }
  };

  return (
    <form onSubmit={handleSubmit} className="leave-form">
      <h3>Apply for Leave</h3>
      {message && <p>{message}</p>}
      <label>Start Date</label>
      <input type="date" value={startDate} onChange={(e) => setStartDate(e.target.value)} required />
      <label>End Date</label>
      <input type="date" value={endDate} onChange={(e) => setEndDate(e.target.value)} required />
      <label>Reason</label>
      <textarea value={reason} onChange={(e) => setReason(e.target.value)} required />
      <button type="submit">Submit</button>
    </form>
  );
}