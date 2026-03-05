import React from 'react';

const AnalyticsCard = ({ analytics }) => {
  if (!analytics) return null;

  const statsItems = [
    {
      label: 'Total Submissions',
      value: analytics.totalSubmissions,
      color: 'bg-blue-500',
    },
    {
      label: 'Accepted',
      value: analytics.acceptedSubmissions,
      color: 'bg-green-500',
    },
    {
      label: 'Problems Solved',
      value: analytics.totalProblems,
      color: 'bg-purple-500',
    },
    {
      label: 'Completion Rate',
      value: `${analytics.completionRate?.toFixed(1) || 0}%`,
      color: 'bg-orange-500',
    },
  ];

  return (
    <div className="bg-white rounded-lg shadow-lg p-8 mb-8">
      <h2 className="text-2xl font-bold text-gray-900 mb-6">Your Progress</h2>
      
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        {statsItems.map((item, idx) => (
          <div key={idx} className="card">
            <div className={`${item.color} h-12 w-12 rounded-lg mb-4`}></div>
            <p className="text-gray-600 text-sm font-medium">{item.label}</p>
            <p className="text-3xl font-bold text-gray-900 mt-2">{item.value}</p>
          </div>
        ))}
      </div>

      {analytics.difficultyDistribution && Object.keys(analytics.difficultyDistribution).length > 0 && (
        <div className="mt-8 pt-8 border-t border-gray-200">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Problems by Difficulty</h3>
          <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
            {Object.entries(analytics.difficultyDistribution).map(([difficulty, count]) => (
              <div key={difficulty} className="text-center">
                <p className="text-gray-600 text-sm">{difficulty}</p>
                <p className="text-2xl font-bold text-primary">{count}</p>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  );
};

export default AnalyticsCard;
