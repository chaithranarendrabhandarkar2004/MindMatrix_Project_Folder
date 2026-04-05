import { useState } from 'react';
import { CHARACTERS, COUNTRIES } from '../constants';

export const AccountSection = ({ player, setPlayer }: any) => {
  const [isOpen, setIsOpen] = useState(false);

  return (
    <>
      <button 
        onClick={() => setIsOpen(true)}
        className="flex items-center p-2 rounded-full shadow-lg border-4 border-transparent hover:scale-105 transition-transform"
      >
        <img src={player.char.img} alt={player.char.name} className="w-10 h-10 rounded-full object-cover" />
      </button>

      {isOpen && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white p-6 rounded-3xl shadow-2xl w-80">
            <h2 className="text-2xl font-bold mb-4">Player Profile</h2>
            <input 
              type="text" 
              value={player.name} 
              onChange={(e) => setPlayer({...player, name: e.target.value})}
              className="block w-full p-2 mb-4 border rounded-xl"
              placeholder="Enter Name"
            />
            <div className="grid grid-cols-3 gap-2 mb-4">
              {CHARACTERS.map(char => (
                <button 
                  key={char.name} 
                  onClick={() => setPlayer({...player, char})}
                  className={`p-1 rounded-full ${player.char.name === char.name ? 'bg-yellow-200' : ''}`}
                >
                  <img src={char.img} alt={char.name} className="w-12 h-12 rounded-full object-cover" />
                </button>
              ))}
            </div>
            <select 
              value={player.country} 
              onChange={(e) => setPlayer({...player, country: e.target.value})}
              className="block w-full p-2 mb-4 border rounded-xl"
            >
              {COUNTRIES.map(c => <option key={c} value={c}>{c}</option>)}
            </select>
            <button 
              onClick={() => setIsOpen(false)}
              className="w-full p-2 bg-green-500 text-white rounded-xl font-bold"
            >
              Save
            </button>
          </div>
        </div>
      )}
    </>
  );
};
