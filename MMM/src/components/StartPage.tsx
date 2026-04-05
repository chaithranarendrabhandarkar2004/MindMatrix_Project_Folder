import { useState } from 'react';
import { ThemeSwitcher } from './ThemeSwitcher';
import { AccountSection } from './AccountSection';
import { COUNTRIES, CHARACTERS } from '../constants';

export const StartPage = ({ theme, setTheme, onStart, player, setPlayer, onLevels }: any) => {
  return (
    <div className={`flex flex-col items-center justify-center min-h-screen p-8 ${theme.bg} ${theme.text}`}>
      <div className="absolute top-4 left-4 flex flex-row items-center gap-4">
        <AccountSection player={player} setPlayer={setPlayer} />
        <ThemeSwitcher currentTheme={theme} setTheme={setTheme} />
        <button 
          onClick={onLevels}
          className="p-2 bg-blue-500 text-white rounded-full hover:bg-blue-600"
          title="Levels"
        >
          📋
        </button>
      </div>
      
      <h1 className="text-6xl font-bold mb-12 text-center">Memory Match Master</h1>
      
      <button 
        onClick={onStart}
        className="px-12 py-6 bg-green-500 text-white rounded-full text-3xl font-bold hover:bg-green-600 shadow-xl border-b-8 border-green-700 active:border-b-0 transition-all"
      >
        Ready to Play
      </button>
    </div>
  );
};
