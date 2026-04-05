import { Circle, User, Heart, Frown, Brain } from 'lucide-react';
import { motion } from 'framer-motion';

export const DollCharacter = ({ state }: { state: 'idle' | 'happy' | 'thinking' | 'sad' }) => {
  const variants = {
    idle: { y: [0, -5, 0], transition: { repeat: Infinity, duration: 2 } },
    happy: { scale: [1, 1.1, 1], rotate: [0, 5, -5, 0], transition: { repeat: Infinity, duration: 0.5 } },
    thinking: { rotate: [0, -5, 5, 0], transition: { repeat: Infinity, duration: 1 } },
    sad: { x: [0, -3, 3, -3, 3, 0], transition: { repeat: Infinity, duration: 0.5 } },
  };

  return (
    <motion.div 
      className="flex flex-col items-center p-6 bg-pink-100 rounded-full shadow-lg border-4 border-pink-300"
      animate={state}
      variants={variants}
    >
      <div className="relative">
        <Circle size={64} className="text-pink-400 fill-pink-200" />
        <div className="absolute top-4 left-4 flex gap-2">
            <div className="w-2 h-2 bg-black rounded-full"></div>
            <div className="w-2 h-2 bg-black rounded-full"></div>
        </div>
        {state === 'idle' && <div className="absolute bottom-4 left-6 w-4 h-1 bg-black rounded-full"></div>}
        {state === 'happy' && <Heart size={24} className="absolute bottom-2 left-5 text-red-500 fill-red-500" />}
        {state === 'sad' && <Frown size={24} className="absolute bottom-2 left-5 text-gray-700" />}
        {state === 'thinking' && <Brain size={24} className="absolute bottom-2 left-5 text-blue-500" />}
      </div>
      <p className="mt-4 font-bold text-lg text-pink-800">
        {state === 'idle' && "Ready to play?"}
        {state === 'happy' && "Yay, correct!"}
        {state === 'thinking' && "Hmm..."}
        {state === 'sad' && "Oops, wrong!"}
      </p>
    </motion.div>
  );
};
