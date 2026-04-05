import { useState } from 'react';

export const LevelListPage = ({ currentLevel, setLevel, onBack, onStart }: any) => {
  const levels = Array.from({ length: 50 }, (_, i) => i + 1);

  return (
    <div className="flex flex-col items-center min-h-screen p-8">
      <h2 className="text-4xl font-bold mb-8">Select Level</h2>
      <div className="grid grid-cols-5 gap-4 mb-8">
        {levels.map(level => (
          <button
            key={level}
            onClick={() => {
              setLevel(level);
              onStart();
            }}
            className={`p-4 rounded-xl font-bold ${level <= currentLevel ? 'bg-blue-500 text-white' : 'bg-gray-300 text-gray-500 cursor-not-allowed'}`}
            disabled={level > currentLevel}
          >
            {level}
          </button>
        ))}
      </div>
      <button 
        onClick={onBack}
        className="px-8 py-4 bg-gray-500 text-white rounded-full text-xl font-bold hover:bg-gray-600 shadow-xl"
      >
        Back
      </button>
    </div>
  );
};
