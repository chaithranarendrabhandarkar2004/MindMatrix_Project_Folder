/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import { useState } from 'react';
import { THEMES, getLevelConfig, HINT_COST, CHARACTERS, COUNTRIES } from './constants';
import { ThemeSwitcher } from './components/ThemeSwitcher';
import { AccountSection } from './components/AccountSection';
import { GameGrid } from './components/GameGrid';
import { DollCharacter } from './components/CartoonCharacter';
import { RewardPage } from './components/RewardPage';
import { StartPage } from './components/StartPage';
import { LevelListPage } from './components/LevelListPage';

export default function App() {
  const [level, setLevel] = useState(1);
  const [money, setMoney] = useState(100);
  const [theme, setTheme] = useState(THEMES.DORAEMON);
  const [player, setPlayer] = useState({ name: 'Player', char: CHARACTERS[0], country: COUNTRIES[0] });
  const [characterState, setCharacterState] = useState<'idle' | 'happy' | 'thinking' | 'sad'>('idle');
  const [gameState, setGameState] = useState<'start' | 'playing' | 'reward' | 'failed' | 'levels'>('start');
  const [retryCount, setRetryCount] = useState(0);
  const [hintRequested, setHintRequested] = useState(false);

  const levelConfig = getLevelConfig(level);

  const handleWin = () => {
    setCharacterState('happy');
    setGameState('reward');
  };

  const handleFail = () => {
    setCharacterState('sad');
    setGameState('failed');
  };

  const handleRetry = () => {
    setRetryCount(c => c + 1);
    setCharacterState('idle');
    setGameState('playing');
  };

  const handleCorrectMatch = () => {
    setCharacterState('happy');
    setTimeout(() => setCharacterState('idle'), 1000);
  };

  const handleWrongMatch = () => {
    setCharacterState('sad');
    setTimeout(() => setCharacterState('idle'), 1000);
  };

  const handleNextLevel = () => {
    setMoney(m => m + levelConfig.reward);
    setLevel(l => Math.min(l + 1, 50));
    setCharacterState('idle');
    setGameState('playing');
  };

  const handleHint = () => {
    if (money >= HINT_COST) {
      setMoney(m => m - HINT_COST);
      setHintRequested(true);
      setTimeout(() => setHintRequested(false), 1000);
    }
  };

  return (
    <div 
      className={`min-h-screen p-4 ${theme.bg} ${theme.text} transition-colors`}
      style={{ 
        backgroundImage: `linear-gradient(rgba(255,255,255,0.7), rgba(255,255,255,0.7)), url(${theme.bgImg})`,
        backgroundSize: 'cover',
        backgroundPosition: 'center',
        backgroundAttachment: 'fixed'
      }}
    >
      {gameState === 'start' ? (
        <StartPage theme={theme} setTheme={setTheme} onStart={() => setGameState('playing')} player={player} setPlayer={setPlayer} onLevels={() => setGameState('levels')} />
      ) : gameState === 'levels' ? (
        <LevelListPage currentLevel={level} setLevel={setLevel} onBack={() => setGameState('start')} onStart={() => setGameState('playing')} />
      ) : gameState === 'playing' ? (
        <>
          <header className="flex justify-between items-center mb-8">
            <div className="flex flex-row items-center gap-4">
              <button 
                onClick={() => setGameState('start')}
                className="p-2 bg-gray-200 rounded-full hover:bg-gray-300"
              >
                🏠
              </button>
              <button 
                onClick={() => setGameState('levels')}
                className="p-2 bg-gray-200 rounded-full hover:bg-gray-300"
              >
                📋
              </button>
              <AccountSection player={player} setPlayer={setPlayer} />
              <ThemeSwitcher currentTheme={theme} setTheme={setTheme} />
            </div>
            <div className="text-right">
              <p className="font-bold">Level: {level}</p>
              <p className="font-bold">Money: ${money}</p>
            </div>
          </header>
          
          <div className="grid md:grid-cols-4 gap-8">
            <div className="md:col-span-3">
              <GameGrid key={level + retryCount} level={level} config={levelConfig} onWin={handleWin} onFail={handleFail} theme={theme} hintRequested={hintRequested} onCorrectMatch={handleCorrectMatch} onWrongMatch={handleWrongMatch} />
            </div>
            <div className="md:col-span-1">
              <DollCharacter state={characterState} />
              <button 
                onClick={handleHint}
                disabled={money < HINT_COST}
                className="mt-4 w-full p-2 bg-yellow-500 rounded-xl font-bold disabled:opacity-50"
              >
                Use Hint (-${HINT_COST})
              </button>
            </div>
          </div>
        </>
      ) : gameState === 'failed' ? (
        <div className="flex flex-col items-center justify-center min-h-screen">
          <h2 className="text-4xl font-bold mb-8">Level Failed!</h2>
          <div className="flex gap-4">
            <button 
              onClick={handleRetry}
              className="px-8 py-4 bg-red-500 text-white rounded-full text-2xl font-bold hover:bg-red-600 shadow-xl"
            >
              Retry Level
            </button>
            <button 
              onClick={() => setGameState('start')}
              className="px-8 py-4 bg-gray-500 text-white rounded-full text-2xl font-bold hover:bg-gray-600 shadow-xl"
            >
              Home
            </button>
          </div>
        </div>
      ) : (
        <div className="flex flex-col items-center justify-center min-h-screen">
          <RewardPage level={level} reward={levelConfig.reward} onNext={handleNextLevel} />
          <button 
            onClick={() => setGameState('start')}
            className="mt-8 px-8 py-4 bg-gray-500 text-white rounded-full text-2xl font-bold hover:bg-gray-600 shadow-xl"
          >
            Home
          </button>
        </div>
      )}
    </div>
  );
}
