import React from 'react';
import { Link } from 'react-router-dom';

const AlgorithmCard = ({ algorithm }) => {
  const difficultyColorMap = {
    EASY: 'bg-green-100 text-green-800',
    MEDIUM: 'bg-yellow-100 text-yellow-800',
    HARD: 'bg-orange-100 text-orange-800',
    EXPERT: 'bg-red-100 text-red-800',
  };

  return (
    <Link to={`/algorithm/${algorithm.id}`}>
      <div className="card cursor-pointer transform hover:scale-105 transition duration-200">
        <div className="flex justify-between items-start mb-4">
          <h3 className="text-lg font-semibold text-gray-900 flex-1">{algorithm.name}</h3>
          <span className={`px-3 py-1 rounded-full text-xs font-semibold ${difficultyColorMap[algorithm.difficulty]}`}>
            {algorithm.difficulty}
          </span>
        </div>
        
        <p className="text-gray-600 text-sm mb-4 line-clamp-2">{algorithm.description}</p>
        
        <div className="flex items-center justify-between">
          <span className="text-sm text-gray-500">{algorithm.category}</span>
          <span className="text-primary text-sm font-semibold hover:underline">Solve →</span>
        </div>
      </div>
    </Link>
  );
};

export default AlgorithmCard;
