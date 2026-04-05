import { useState } from 'react';
import { THEMES } from '../constants';

export const ThemeSwitcher = ({ currentTheme, setTheme }: any) => {
  const [isOpen, setIsOpen] = useState(false);

  return (
    <>
      <button
        onClick={() => setIsOpen(true)}
        className="w-10 h-10 rounded-full flex items-center justify-center font-bold text-lg border-4 border-transparent shadow-lg hover:scale-105 transition-transform"
      >
        🎨
      </button>

      {isOpen && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white p-6 rounded-3xl shadow-2xl w-80">
            <h2 className="text-2xl font-bold mb-4">Choose Theme</h2>
            <div className="grid grid-cols-1 gap-4">
              {Object.values(THEMES).map(theme => (
                <button
                  key={theme.name}
                  onClick={() => { setTheme(theme); setIsOpen(false); }}
                  className={`p-2 rounded-xl flex items-center gap-4 border-2 ${currentTheme.name === theme.name ? 'border-yellow-400 bg-yellow-50' : 'border-gray-200'}`}
                >
                  <img src={theme.img} alt={theme.name} className="w-12 h-12 object-contain" />
                  <span className="font-bold">{theme.name}</span>
                </button>
              ))}
            </div>
            <button 
              onClick={() => setIsOpen(false)}
              className="w-full mt-4 p-2 bg-gray-200 rounded-xl font-bold"
            >
              Close
            </button>
          </div>
        </div>
      )}
    </>
  );
};
