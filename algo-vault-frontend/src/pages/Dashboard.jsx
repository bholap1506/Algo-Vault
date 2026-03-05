import React, { useState, useEffect } from 'react';
import { analyticsAPI, algorithmAPI } from '../services/api';
import AnalyticsCard from '../components/AnalyticsCard';
import AlgorithmList from '../components/AlgorithmList';

const Dashboard = () => {
  const [analytics, setAnalytics] = useState(null);
  const [algorithms, setAlgorithms] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const userId = 1; // Replace with actual user ID from auth

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      setLoading(true);
      const [analyticsRes, algorithmsRes] = await Promise.all([
        analyticsAPI.getProgressAnalytics(userId),
        algorithmAPI.getAllAlgorithms(),
      ]);

      setAnalytics(analyticsRes.data);
      setAlgorithms(algorithmsRes.data);
      setError(null);
    } catch (err) {
      setError('Failed to load dashboard data');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="flex items-center justify-center h-screen">Loading...</div>;
  }

  if (error) {
    return <div className="text-red-500 text-center mt-10">{error}</div>;
  }

  return (
    <div className="container-main py-8">
      <h1 className="text-4xl font-bold text-gray-900 mb-8">AlgoVault Dashboard</h1>
      
      {analytics && <AnalyticsCard analytics={analytics} />}
      
      <div className="mt-12">
        <h2 className="text-2xl font-bold text-gray-900 mb-6">Algorithm Problems</h2>
        <AlgorithmList algorithms={algorithms} />
      </div>
    </div>
  );
};

export default Dashboard;
