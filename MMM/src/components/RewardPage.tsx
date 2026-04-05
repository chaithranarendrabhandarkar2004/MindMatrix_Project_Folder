export const RewardPage = ({ level, reward, onNext }: any) => {
  return (
    <div className="flex flex-col items-center justify-center h-screen p-8 text-center">
      <h2 className="text-4xl font-bold mb-4">Level {level} Complete!</h2>
      <p className="text-2xl mb-8">You earned ${reward}!</p>
      <button 
        onClick={onNext}
        className="px-8 py-4 bg-green-500 text-white rounded-2xl text-xl font-bold hover:bg-green-600"
      >
        Next Level
      </button>
    </div>
  );
};
