import React from 'react';
import AlgorithmCard from './AlgorithmCard';

const AlgorithmList = ({ algorithms }) => {
  if (!algorithms || algorithms.length === 0) {
    return <div className="text-center text-gray-500">No algorithms available</div>;
  }

  // Group algorithms by difficulty
  const grouped = algorithms.reduce((acc, algo) => {
    const difficulty = algo.difficulty || 'UNKNOWN';
    if (!acc[difficulty]) acc[difficulty] = [];
    acc[difficulty].push(algo);
    return acc;
  }, {});

  const difficultyOrder = ['EASY', 'MEDIUM', 'HARD', 'EXPERT'];
  const difficultyColors = {
    EASY: 'text-green-600',
    MEDIUM: 'text-yellow-600',
    HARD: 'text-orange-600',
    EXPERT: 'text-red-600',
  };

  return (
    <div className="space-y-8">
      {difficultyOrder.map(difficulty => {
        if (!grouped[difficulty]) return null;

        return (
          <div key={difficulty}>
            <h3 className={`text-xl font-semibold ${difficultyColors[difficulty]} mb-4`}>
              {difficulty} ({grouped[difficulty].length})
            </h3>
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {grouped[difficulty].map(algo => (
                <AlgorithmCard key={algo.id} algorithm={algo} />
              ))}
            </div>
          </div>
        );
      })}
    </div>
  );
};

export default AlgorithmList;
